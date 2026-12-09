package com.jkweilai.stock.service.impl;

import com.jkweilai.stock.entity.InventoryStock;
import com.jkweilai.stock.mapper.InventoryStockMapper;
import com.jkweilai.stock.service.InventoryStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryStockServiceImpl implements InventoryStockService {

    private final InventoryStockMapper inventoryStockMapper;

    @Transactional
    @Override
    public InventoryStock increaseStock(InventoryStock inventoryStock) {

        // 根据商品id查询库存
        InventoryStock inventoryStockFromDB = inventoryStockMapper.selectByProductId(inventoryStock.getProductId());

        if(inventoryStockFromDB == null) {
            inventoryStockMapper.insert(inventoryStock);
        }else{
            // 更新内存
            inventoryStock.setStock(inventoryStock.getStock() + inventoryStockFromDB.getStock());
            // 更新库存
            inventoryStockMapper.update(inventoryStock);
        }

        // 模拟异常
        //int i = 10 / 0;

        return inventoryStock;
    }
}
