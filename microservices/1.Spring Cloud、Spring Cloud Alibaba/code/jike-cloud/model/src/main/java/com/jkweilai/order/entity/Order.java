package com.jkweilai.order.entity;

import com.jkweilai.product.entity.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class Order {
    private String id;
    private BigDecimal totalAmount;
    private String userId;
    private String nickName;
    private String address;
    private List<Product> productList;
}