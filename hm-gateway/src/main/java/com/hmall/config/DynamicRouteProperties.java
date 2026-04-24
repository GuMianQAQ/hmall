package com.hmall.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "hm.gateway.routes")
public class DynamicRouteProperties {

    private boolean enabled = true;

    private String dataId = "gateway-routes.json";

    private String group = "DEFAULT_GROUP";

    private long timeoutMs = 3000L;
}
