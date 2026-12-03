package org.harry.spring.controller;

import org.harry.spring.service.OrderService;

public class OrderController {
    private OrderService orderService = null;

    public OrderController(OrderService o) {
        this.orderService = o;
    }
    public void saveOrder() {
        this.orderService.save();
    }
}
