package com.jkweilai.gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractNameValueGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class OnceTokenGatewayFilterFactory extends AbstractNameValueGatewayFilterFactory {


    @Override
    public GatewayFilter apply(NameValueConfig config) { // config 对象中封装了过滤器的配置信息，在 application.yml文件中。
        // 生产一个过滤器对象
        return new GatewayFilter() {
            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

                /*return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                    ServerHttpResponse response = exchange.getResponse();
                    HttpHeaders headers = response.getHeaders();
                    String value = config.getValue();
                    if("uuid".equalsIgnoreCase(value)){
                        value = UUID.randomUUID().toString();
                    }
                    if("jwt".equalsIgnoreCase(value)){
                        value = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNzE5ODQ2MDAwLCJleHAiOjE3MTk4NDk2MDB9.7fXy5XZvZ3Kj9lQyWw8Xo6dT7rR1gH2qY4bN7cP0uM";
                    }
                    headers.add(config.getName(), value);
                }));*/

                //1.前置过滤
                //2.放行
                //3.后置过滤

                // 因为是对响应进行过滤，因此一上来就应该放行
                Mono<Void> execution = chain.filter(exchange);
                // 放行后，then表示然后，在then中启动一个异步线程来完成向响应头中添加数据
                return execution.then(Mono.fromRunnable(() -> {
                    // 获取响应对象
                    ServerHttpResponse response = exchange.getResponse();
                    // 获取响应头对象
                    HttpHeaders headers = response.getHeaders();
                    // 从配置信息中获取value
                    String value = config.getValue();

                    if("uuid".equalsIgnoreCase(value)){
                        value = UUID.randomUUID().toString();
                    }
                    if("jwt".equalsIgnoreCase(value)){
                        value = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6IkpvaG4gRG9lIiwiaWF0IjoxNzE5ODQ2MDAwLCJleHAiOjE3MTk4NDk2MDB9.7fXy5XZvZ3Kj9lQyWw8Xo6dT7rR1gH2qY4bN7cP0uM";
                    }
                    // 添加到响应头就行，其他的不用管。
                    headers.add(config.getName(), value);
                }));
            }
        };
    }

}
