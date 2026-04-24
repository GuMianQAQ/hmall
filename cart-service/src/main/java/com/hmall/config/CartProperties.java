package com.hmall.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "hm.cart")
public class CartProperties {
    /**
     * Maximum number of distinct cart items allowed for one user.
     */
    private Integer maxAmount = 10;
}
