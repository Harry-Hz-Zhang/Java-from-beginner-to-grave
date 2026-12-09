package com.jkweilai.order.feign;

import com.jkweilai.order.feign.fallback.ProductFeignClientFallback;
import com.jkweilai.product.entity.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// 1.该注解用来声明该接口是一个Feign客户端，Feign客户端可以发送HTTP请求。
// 2.Feign客户端必须使用 @FeignClient 标注，并且提供name/value属性，这个name/value属性用来指定远程服务的名称。
// 3.使用fallback属性指定兜底回调（完成注册。）
@FeignClient(name = "service-product", fallback = ProductFeignClientFallback.class)
//@FeignClient(name = "service-product")
public interface ProductFeignClient {

    // 这个方法不用写，要复制。
    // 通常这个方法的写法和 Controller 中的方法保持一致。
    // 这个 @GetMapping("/api/product/{id}") 不是接收请求，而是发送请求。
    @GetMapping("/api/product/{id}")
    Product getProductById(@PathVariable("id") String id); // 反向反过来了：id ==赋值给==> {id}

}
