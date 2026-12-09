package com.jkweilai.orchestrator.feign;

import com.jkweilai.stock.entity.InventoryStock;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "inventory-stock")
public interface InventoryStockFeignClient {

    @PostMapping("/api/stock/increase")
    InventoryStock increaseStock(@RequestParam Long productId,
                                        @RequestParam Integer stock);
}
