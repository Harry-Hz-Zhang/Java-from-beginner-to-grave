package com.jkweilai.stock.entity;

import lombok.Data;

// 库存
@Data
public class InventoryStock {
    // 商品id
    private Long productId;
    // 当前库存数量
    private Integer stock;
    // 预占库存
    private Integer lockedStock;
}
