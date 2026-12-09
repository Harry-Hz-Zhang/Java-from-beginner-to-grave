package com.jkweilai.payable.entity;

import lombok.Data;

import java.math.BigDecimal;

// 应付账款
@Data
public class AccountPayable {
    // 主键
    private Long id;
    // 关联 采购订单id
    private Long orderId;
    // 应付金额
    private BigDecimal amount;
    // 状态：UNPAID/PAID
    private String status;
    // 创建时间：2025-10-01 12:00:00
    private String createTime;
}
