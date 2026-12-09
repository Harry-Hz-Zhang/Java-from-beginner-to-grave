package com.jkweilai.order.service.impl;

import com.jkweilai.order.entity.PurchaseOrder;
import com.jkweilai.order.mapper.PurchaseOrderMapper;
import com.jkweilai.order.service.PurchaseOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

    private final PurchaseOrderMapper purchaseOrderMapper;

    // 添加事务控制，最起码保证这个方法本身是没问题的。
    @Transactional
    @Override
    public PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder) {

        // 状态
        purchaseOrder.setStatus("CREATED");

        // 创建时间
        String createTime = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now());
        purchaseOrder.setCreateTime(createTime);

        int rows = purchaseOrderMapper.insert(purchaseOrder);

        // 模拟异常
        //int i = 10 / 0;

        // 保存采购订单
        return rows == 1 ? purchaseOrder : null;
    }
}
