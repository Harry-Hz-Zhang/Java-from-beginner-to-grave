package com.jkweilai.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

// 全局过滤器一般都要实现两个接口：GlobalFilter（用来标识这是一个全局过滤器：作用于所有的路由）、Ordered（这个接口直接决定了过滤器的顺序）
@Component // 这个注解是必须要添加的。注册一个全局过滤器。
@Slf4j
public class RtGlobalFilter implements GlobalFilter, Ordered {

    // 实现 GlobalFilter 之后，必须实现其中的：filter 方法。
    // 像 java web中的Filter，实现Filter接口之后必须实现 doFilter方法。（chain.doFilter()，执行下一个过滤器，下面没有过滤器则执行最终目标Servlet）

    // 第一个参数：ServerWebExchange（通过这个对象可以获取request和response对象。）
    // 第二个参数：过滤器链对象 GatewayFilterChain（在这个链条上有很多过滤器，按照一定的顺序[order值]排列）
    // chain中的filter()方法直接决定了是否继续执行下一个资源。
    // 和java web中的过滤器最大的区别：gateway中的过滤器是基于响应式的。（非阻塞的。）
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // java web中Filter的代码

        // 阻塞式
        /*// 第一步
        System.out.println("前置过滤");
        long begin = System.currentTimeMillis();

        // 第二步
        chain.doFilter(request, response);

        // 第三步（这里的代码要执行，必须等第二步执行结束。）
        long end = System.currentTimeMillis();
        System.out.println("后置过滤");*/


        // 前置过滤
        ServerHttpRequest request = exchange.getRequest();
        ServerHttpResponse response = exchange.getResponse();

        String uri = request.getURI().toString();
        long begin = System.currentTimeMillis();
        log.info("uri:{}开始，时间{}", uri, begin);
        // =====================以上是前置过滤========================

        // 非阻塞式（响应式）
        // 响应结束的时候，注册在 doFinally 方法中的回调会被自动调用。(WebFlux风格的代码都是这种格式。)
        // 放行（执行下一个过滤器，下面没有过滤器了，则执行目标）
        Mono<Void> execution = chain.filter(exchange).doFinally((result) -> {
            // 注意：响应式编程的后置过滤需要编写到 doFinally 方法中。
            // doFinally 是响应式编程的"最终回调"，无论请求成功、失败还是取消，它都会在 响应式流 结束时执行
            long end = System.currentTimeMillis();
            log.info("uri:{}结束，耗时:{}", uri, end - begin);
        });

        // 一定要返回这个执行对象。（WebFlux响应式编程中比较核心的一个对象：Mono）
        return execution;
    }

    // 返回值决定了优先级，值越小优先级越高。
    @Override
    public int getOrder() {
        return 0;
    }
}
