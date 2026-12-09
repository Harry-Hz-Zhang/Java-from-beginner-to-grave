package com.jkweilai.stock.controller;

import com.jkweilai.stock.entity.InventoryStock;
import com.jkweilai.stock.service.InventoryStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/stock")
@RestController
@RequiredArgsConstructor
public class InventoryStockController {

    private final InventoryStockService inventoryStockService;

    @PostMapping("/increase")
    public InventoryStock increaseStock(@RequestParam Long productId,
                                        @RequestParam Integer stock) {
        InventoryStock inventoryStock = new InventoryStock();
        // 设置库存数量
        inventoryStock.setStock(stock);
        // 设置商品id
        inventoryStock.setProductId(productId);

        // 增加库存
        return inventoryStockService.increaseStock(inventoryStock);
    }
}
