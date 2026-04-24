package com.hmall.route;

import com.alibaba.cloud.nacos.NacosDiscoveryProperties;
import com.alibaba.nacos.api.NacosFactory;
import com.alibaba.nacos.api.PropertyKeyConst;
import com.alibaba.nacos.api.config.ConfigService;
import com.alibaba.nacos.api.config.listener.Listener;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hmall.config.DynamicRouteProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.cloud.gateway.event.RefreshRoutesEvent;
import org.springframework.cloud.gateway.filter.FilterDefinition;
import org.springframework.cloud.gateway.handler.predicate.PredicateDefinition;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionWriter;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

@Slf4j
@Component
@RequiredArgsConstructor
public class NacosDynamicRouteService implements ApplicationRunner {

    private final RouteDefinitionWriter routeDefinitionWriter;
    private final ApplicationEventPublisher publisher;
    private final ObjectMapper objectMapper;
    private final NacosDiscoveryProperties nacosDiscoveryProperties;
    private final DynamicRouteProperties routeProperties;

    private final Set<String> dynamicRouteIds = ConcurrentHashMap.newKeySet();
    private ConfigService configService;

    @Override
    public void run(ApplicationArguments args) {
        if (!routeProperties.isEnabled()) {
            return;
        }
        try {
            configService = NacosFactory.createConfigService(buildNacosProperties());
            String configInfo = configService.getConfig(
                    routeProperties.getDataId(),
                    routeProperties.getGroup(),
                    routeProperties.getTimeoutMs()
            );
            refreshRoutes(configInfo);
            configService.addListener(routeProperties.getDataId(), routeProperties.getGroup(), new Listener() {
                @Override
                public Executor getExecutor() {
                    return null;
                }

                @Override
                public void receiveConfigInfo(String configInfo) {
                    refreshRoutes(configInfo);
                }
            });
        } catch (Exception e) {
            log.error("Failed to initialize Nacos dynamic gateway routes", e);
        }
    }

    private Properties buildNacosProperties() {
        Properties properties = new Properties();
        properties.put(PropertyKeyConst.SERVER_ADDR, nacosDiscoveryProperties.getServerAddr());
        if (StringUtils.hasText(nacosDiscoveryProperties.getUsername())) {
            properties.put(PropertyKeyConst.USERNAME, nacosDiscoveryProperties.getUsername());
        }
        if (StringUtils.hasText(nacosDiscoveryProperties.getPassword())) {
            properties.put(PropertyKeyConst.PASSWORD, nacosDiscoveryProperties.getPassword());
        }
        if (StringUtils.hasText(nacosDiscoveryProperties.getNamespace())) {
            properties.put(PropertyKeyConst.NAMESPACE, nacosDiscoveryProperties.getNamespace());
        }
        return properties;
    }

    private void refreshRoutes(String configInfo) {
        if (!StringUtils.hasText(configInfo)) {
            log.warn("Nacos dynamic route config is empty, dataId: {}, group: {}",
                    routeProperties.getDataId(), routeProperties.getGroup());
            return;
        }
        try {
            List<RouteDefinition> routes = parseRouteDefinitions(configInfo);
            updateRouteDefinitions(routes);
            log.info("Loaded {} dynamic gateway routes from Nacos", routes.size());
        } catch (Exception e) {
            log.error("Failed to refresh dynamic gateway routes from Nacos", e);
        }
    }

    private List<RouteDefinition> parseRouteDefinitions(String configInfo) throws Exception {
        JsonNode root = objectMapper.readTree(configInfo);
        if (!root.isArray()) {
            throw new IllegalArgumentException("gateway-routes.json must be a JSON array");
        }
        List<RouteDefinition> routes = new ArrayList<>();
        for (JsonNode node : root) {
            routes.add(parseRouteDefinition(node));
        }
        return routes;
    }

    private RouteDefinition parseRouteDefinition(JsonNode node) throws Exception {
        String id = requiredText(node, "id");
        String uri = requiredText(node, "uri");
        RouteDefinition route = new RouteDefinition();
        route.setId(id);
        route.setUri(URI.create(uri));
        if (node.has("order")) {
            route.setOrder(node.get("order").asInt());
        }
        route.setPredicates(parsePredicates(node.get("predicates")));
        route.setFilters(parseFilters(node.get("filters")));
        route.setMetadata(parseMetadata(node.get("metadata")));
        return route;
    }

    private String requiredText(JsonNode node, String fieldName) {
        JsonNode value = node.get(fieldName);
        if (value == null || !StringUtils.hasText(value.asText())) {
            throw new IllegalArgumentException("Route field '" + fieldName + "' must not be empty");
        }
        return value.asText();
    }

    private List<PredicateDefinition> parsePredicates(JsonNode predicatesNode) throws Exception {
        if (predicatesNode == null || predicatesNode.isNull()) {
            return Collections.emptyList();
        }
        List<PredicateDefinition> predicates = new ArrayList<>();
        for (JsonNode predicateNode : predicatesNode) {
            if (predicateNode.isTextual()) {
                predicates.add(new PredicateDefinition(predicateNode.asText()));
            } else {
                predicates.add(objectMapper.treeToValue(predicateNode, PredicateDefinition.class));
            }
        }
        return predicates;
    }

    private List<FilterDefinition> parseFilters(JsonNode filtersNode) throws Exception {
        if (filtersNode == null || filtersNode.isNull()) {
            return Collections.emptyList();
        }
        List<FilterDefinition> filters = new ArrayList<>();
        for (JsonNode filterNode : filtersNode) {
            if (filterNode.isTextual()) {
                filters.add(new FilterDefinition(filterNode.asText()));
            } else {
                filters.add(objectMapper.treeToValue(filterNode, FilterDefinition.class));
            }
        }
        return filters;
    }

    private Map<String, Object> parseMetadata(JsonNode metadataNode) throws Exception {
        if (metadataNode == null || metadataNode.isNull()) {
            return Collections.emptyMap();
        }
        return objectMapper.convertValue(metadataNode, new TypeReference<Map<String, Object>>() {
        });
    }

    private void updateRouteDefinitions(List<RouteDefinition> routes) {
        Flux.fromIterable(dynamicRouteIds)
                .flatMap(id -> routeDefinitionWriter.delete(Mono.just(id)).onErrorResume(e -> Mono.empty()))
                .thenMany(Flux.fromIterable(routes).flatMap(route -> routeDefinitionWriter.save(Mono.just(route))))
                .then(Mono.fromRunnable(() -> {
                    dynamicRouteIds.clear();
                    routes.forEach(route -> dynamicRouteIds.add(route.getId()));
                    publisher.publishEvent(new RefreshRoutesEvent(this));
                }))
                .block();
    }
}
