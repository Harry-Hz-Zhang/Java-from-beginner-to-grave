package com.jkweilai.order.service;

import com.jkweilai.order.entity.PurchaseOrder;

public interface PurchaseOrderService {

    /**
     * 采购入库：创建采购订单。
     * @param purchaseOrder
     */
    PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder);

}
