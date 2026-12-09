package com.jkweilai.orchestrator.service;

import java.math.BigDecimal;

public interface ProcurementOrchestrationService {
    /**
     * 协调服务：创建采购订单，更新库存，生成应付账款
     * @param supplierId 供应商id
     * @param productId 商品id
     * @param quantity 数量
     * @param totalAmount 总金额
     * @return 订单ID
     */
    Long createPurchaseOrder(Long supplierId, Long productId, Integer quantity, BigDecimal totalAmount);
}