package com.jkweilai.gateway.predicate;

import jakarta.validation.constraints.NotEmpty;
import org.springframework.cloud.gateway.handler.predicate.AbstractRoutePredicateFactory;
import org.springframework.cloud.gateway.handler.predicate.GatewayPredicate;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ServerWebExchange;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

@Component
public class VipRoutePredicateFactory extends AbstractRoutePredicateFactory<VipRoutePredicateFactory.Config> {

    public static final String NAME = "name";
    public static final String VALUE = "value";

    // 无参数构造方法必须提供，让断言工厂使用Config配置。
    public VipRoutePredicateFactory() {
        super(Config.class);
    }

    // 短格式的参数顺序
    @Override
    public List<String> shortcutFieldOrder() {
        return Arrays.asList(NAME,VALUE);
    }

    // 具体的判断规则
    @Override
    public Predicate<ServerWebExchange> apply(Config config) {
        return new GatewayPredicate() {
            // 返回true表示断言通过，false表示不通过。
            @Override
            public boolean test(ServerWebExchange serverWebExchange) {
                // 以下三行代码的逻辑：从request对象中取出查询参数,然后把参数的name和value  与  Config对象中的name和value   进行比对。
                // name相同并且value相同时，断言成功，返回true。
                // 断言的核心判断规则
                ServerHttpRequest request = serverWebExchange.getRequest();
                String value = request.getQueryParams().getFirst(config.name);
                return StringUtils.hasText(value) && value.equals(config.value);
            }
        };
    }

    // 具体的断言配置
    @Validated
    public static class Config {

        @NotEmpty
        private String name;

        private String value;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
