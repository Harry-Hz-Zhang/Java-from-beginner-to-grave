package com.jkweilai.order.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PurchaseOrder {
    // 订单id
    private Long id;
    // 供应商id
    private Long supplierId;
    // 商品id
    private Long productId;
    // 采购数量
    private Integer quantity;
    // 总金额
    private BigDecimal totalAmount;
    // 订单状态：CREATED/FAILED/PAID
    private String status;
    // 创建时间：2026-10-01 12:00:00
    private String createTime;
}
