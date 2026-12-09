package com.jkweilai.product.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Product {
    private String id;
    private BigDecimal price;
    private String name;
    private Integer buyCount;
}
