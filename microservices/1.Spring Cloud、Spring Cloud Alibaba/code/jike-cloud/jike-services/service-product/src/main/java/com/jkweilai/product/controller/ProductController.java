package com.jkweilai.product.controller;

import com.jkweilai.product.entity.Product;
import com.jkweilai.product.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable("id") String id, HttpServletRequest request) {
        // 从request对象中获取请求头的数据
        String hello = request.getHeader("hello");
        System.out.println(hello);

        // 模拟当前这个请求是一个慢调用（因为规则中配置的是大于1秒被视为慢调用。）
        /*try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/

        // 模拟异常（测试熔断策略：异常比例）
        /*Random random = new Random();
        int number = random.nextInt(20);
        if(number > 10){
            int i = 10 / 0;
        }*/

        Product product = productService.getProductById(id);
        return product;
    }
}
