package com.jkweilai.orchestrator.feign;

import com.jkweilai.order.entity.PurchaseOrder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(value = "procurement-order")
public interface PurchaseOrderFeignClient {

    @PostMapping("/api/order/create")
    PurchaseOrder createPurchaseOrder(@RequestParam Long productId,
                                     @RequestParam Long supplierId,
                                     @RequestParam BigDecimal totalAmount,
                                     @RequestParam Integer quantity);
}
