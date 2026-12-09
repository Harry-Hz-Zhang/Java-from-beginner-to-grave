package com.jkweilai.orchestrator.service.impl;

import com.jkweilai.orchestrator.feign.AccountPayableFeignClient;
import com.jkweilai.orchestrator.feign.InventoryStockFeignClient;
import com.jkweilai.orchestrator.feign.PurchaseOrderFeignClient;
import com.jkweilai.orchestrator.service.ProcurementOrchestrationService;
import com.jkweilai.order.entity.PurchaseOrder;
import com.jkweilai.payable.entity.AccountPayable;
import com.jkweilai.stock.entity.InventoryStock;
import lombok.RequiredArgsConstructor;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProcurementOrchestrationServiceImpl implements ProcurementOrchestrationService {

    private final PurchaseOrderFeignClient purchaseOrderFeignClient;
    private final InventoryStockFeignClient inventoryStockFeignClient;
    private final AccountPayableFeignClient accountPayableFeignClient;

    // 核心业务在这里完成
    // 控制分布式事务也是在这里完成
    @GlobalTransactional
    @Override
    public Long createPurchaseOrder(Long supplierId, Long productId, Integer quantity, BigDecimal totalAmount) {

        // 1. 创建采购订单
        PurchaseOrder order = purchaseOrderFeignClient.createPurchaseOrder(productId, supplierId, totalAmount, quantity);

        // 2. 更新库存
        InventoryStock inventoryStock = inventoryStockFeignClient.increaseStock(productId, quantity);

        // 3. 生成账单
        AccountPayable accountPayable = accountPayableFeignClient.generate(order.getId(), totalAmount);

        // 返回订单id
        return order.getId();
    }

}
