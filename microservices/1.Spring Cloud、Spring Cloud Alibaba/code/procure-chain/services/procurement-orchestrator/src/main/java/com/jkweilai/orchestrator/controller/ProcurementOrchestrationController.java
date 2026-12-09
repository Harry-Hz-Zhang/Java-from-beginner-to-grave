package com.jkweilai.orchestrator.controller;

import com.jkweilai.orchestrator.service.ProcurementOrchestrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
public class ProcurementOrchestrationController {

    private final ProcurementOrchestrationService procurementOrchestrationService;

    @PostMapping("/procurement")
    public Long createPurchaseOrder(@RequestParam("supplierId") Long supplierId,
                                    @RequestParam("productId") Long productId,
                                    @RequestParam("quantity") Integer quantity,
                                    @RequestParam("totalAmount") BigDecimal totalAmount) {
        return procurementOrchestrationService.createPurchaseOrder(supplierId, productId, quantity, totalAmount);
    }

}
