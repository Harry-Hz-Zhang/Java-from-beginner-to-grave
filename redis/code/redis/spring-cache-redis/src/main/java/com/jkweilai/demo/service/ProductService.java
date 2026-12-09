package com.jkweilai.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jkweilai.demo.entity.Product;

public interface ProductService extends IService<Product> {

    Product getProductById(Long id);

    Product updateProduct(Product product);

    boolean removeProductById(Long id);
}
