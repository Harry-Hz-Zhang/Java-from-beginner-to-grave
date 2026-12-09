package com.jkweilai.order.interceptor;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.stereotype.Component;

// 请求拦截器实现特定的接口：RequestInterceptor，实现 apply 方法。
@Component
public class ApiKeyRequestInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        // 返回的 configKey 是这个 FeignClient 的标识
        // 特点：FeignClient接口名#方法名(形参)
        String configKey = template.methodMetadata().configKey(); // ProductFeignClient#getProductById(String)
        System.out.println(configKey);
        if(configKey.startsWith("ProductFeignClient")){
            System.out.println("请求拦截器执行了。");
            // 编写拦截的规则。很多请求都需要的公共代码块。
            template.header("hello", "world");
        }
    }

}
