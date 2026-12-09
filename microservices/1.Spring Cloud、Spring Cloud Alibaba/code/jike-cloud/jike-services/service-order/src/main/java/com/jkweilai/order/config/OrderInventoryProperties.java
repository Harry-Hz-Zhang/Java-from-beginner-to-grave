package com.jkweilai.order.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "order.inventory")
public class OrderInventoryProperties {
    private Long timeout;
}
