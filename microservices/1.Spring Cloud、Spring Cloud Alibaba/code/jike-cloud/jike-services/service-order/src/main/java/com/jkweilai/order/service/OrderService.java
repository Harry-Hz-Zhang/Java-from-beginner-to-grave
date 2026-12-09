package com.jkweilai.order.service;

import com.jkweilai.order.entity.Order;

public interface OrderService {

    /**
     * 创建订单的方法
     * @param orderId 订单id
     * @param userId 用户id
     * @return 订单的信息
     */
    Order createOrder(String orderId, String userId);
}
