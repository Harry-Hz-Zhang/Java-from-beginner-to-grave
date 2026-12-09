package com.jkweilai.demo.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jkweilai.demo.entity.Product;
import com.jkweilai.demo.mapper.ProductMapper;
import com.jkweilai.demo.service.ProductService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

// MP
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    // 1.@Cacheable注解是spring框架提供的，专门用于整合缓存数据库而存在的注解。
    // 2.该注解作用是：从缓存中读取数据，如果缓存中没有数据就从数据库中取数据，取到的数据放入缓存中。
    // 3.放入Redis缓存中的数据都需要设置key，该注解中的value和key属性联合起来生成Redis的key
    // 4.假设商品id是123，则生成的Redis的key是：product::123，两个冒号是Spring Cache的默认规则。
    // 5. #id 中的 #是SpEL语法规则，表示将参数id拿到后放到这里。如果取参数，则必须使用 # 开头。
    // 6. @Cacheable 优先读缓存，缓存不存在才执行方法。
    // 底层实现原理是AOP实现的。（动态代理。）
    @Override
    @Cacheable(value = "product", key = "#abc")
    public Product getProductById(Long abc) {
        System.out.println("查询数据库获取产品，ID：" + abc);
        return getById(abc);
    }

    // 1. @CachePut 这个注解标注的方法，每一次都会执行该方法。
    // 2. 方法执行时更新数据库，然后将方法的返回值更新Redis缓存。
    @Override
    @CachePut(value = "product", key = "#product.id")
    public Product updateProduct(Product product) {
        System.out.println("更新数据库中的产品，ID：" + product.getId());
        updateById(product);
        return product;
    }

    // 1. @CacheEvict 执行该方法后清除缓存。
    @Override
    @CacheEvict(value = "product", key = "#id")
    public boolean removeProductById(Long id) {
        System.out.println("删除数据库中的产品，ID：" + id);
        return removeById(id);
    }
}
