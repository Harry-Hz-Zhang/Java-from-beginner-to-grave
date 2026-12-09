package com.jkweilai.order.feign.fallback;

import com.jkweilai.order.feign.ProductFeignClient;
import com.jkweilai.product.entity.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// 兜底数据对应的类的编写：
// 1.兜底数据对应的类使用 @Component 注解进行标注。
// 2.兜底数据对应的类必须使用对应的 FeignClient 接口。
// ProductFeignClientFallback 是给 ProductFeignClient兜底的。
@Component
public class ProductFeignClientFallback implements ProductFeignClient {

    @Override
    public Product getProductById(String id) {

        Product product = new Product();
        product.setId(id);
        product.setName("兜底数据");
        product.setPrice(new BigDecimal(0));
        product.setBuyCount(0);

        return product;
    }

}
