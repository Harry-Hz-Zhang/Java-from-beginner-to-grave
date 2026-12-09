package com.jkweilai.product.service;

import com.jkweilai.product.entity.Product;

public interface ProductService {
    /**
     * 根据id获取商品信息。
     * @param id 商品id
     * @return 商品信息
     */
    Product getProductById(String id);
}
