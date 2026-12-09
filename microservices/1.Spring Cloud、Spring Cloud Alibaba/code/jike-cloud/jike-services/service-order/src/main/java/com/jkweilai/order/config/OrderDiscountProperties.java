package com.jkweilai.order.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

// 订单折扣的配置类。
@Component
@Data
// 使用它可以完成配置信息的批量绑定，并且同时支持动态刷新。
@ConfigurationProperties(prefix = "order.discount")
public class OrderDiscountProperties {
    // 注意：属性名不能随便写，需要和配置信息的键一致。
    private Boolean enable;
    private Double rate;
}
