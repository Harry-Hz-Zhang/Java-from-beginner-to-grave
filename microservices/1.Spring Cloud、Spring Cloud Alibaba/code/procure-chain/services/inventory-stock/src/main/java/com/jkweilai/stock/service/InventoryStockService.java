package com.jkweilai.stock.service;

import com.jkweilai.stock.entity.InventoryStock;

public interface InventoryStockService {
    /**
     * 增加库存
     * @param inventoryStock 库存信息
     * @return 新增的库存
     */
    InventoryStock increaseStock(InventoryStock inventoryStock);
}
