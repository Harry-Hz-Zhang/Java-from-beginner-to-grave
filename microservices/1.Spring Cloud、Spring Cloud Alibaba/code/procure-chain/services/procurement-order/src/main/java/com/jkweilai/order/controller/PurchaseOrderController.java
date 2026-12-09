package com.jkweilai.order.controller;

import com.jkweilai.order.entity.PurchaseOrder;
import com.jkweilai.order.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RequestMapping("/api/order")
@RestController
@RequiredArgsConstructor
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    @PostMapping("/create")
    public PurchaseOrder createPurchaseOrder(@RequestParam Long productId,
                                             @RequestParam Long supplierId,
                                             @RequestParam BigDecimal totalAmount,
                                             @RequestParam Integer quantity) {

        PurchaseOrder purchaseOrder = new PurchaseOrder();
        purchaseOrder.setProductId(productId);
        purchaseOrder.setSupplierId(supplierId);
        purchaseOrder.setTotalAmount(totalAmount);
        purchaseOrder.setQuantity(quantity);

        // 创建采购订单，创建成功则返回订单本身，如果创建失败，则返回null
        return purchaseOrderService.createPurchaseOrder(purchaseOrder);
    }

}