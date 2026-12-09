package com.jkweilai.stock.mapper;

import com.jkweilai.stock.entity.InventoryStock;

public interface InventoryStockMapper {
    /**
     * 根据商品id查询该商品的库存信息。
     * @param productId 商品id
     * @return 库存信息
     */
    InventoryStock selectByProductId(Long productId);

    /**
     * 保存库存信息
     * @param inventoryStock 库存
     * @return 1表示保存成功
     */
    int insert(InventoryStock inventoryStock);

    /**
     * 更新库存信息
     * @param inventoryStock 库存信息
     * @return 1表示更新成功
     */
    int update(InventoryStock inventoryStock);
}
