package org.harry.spring.dao.impl;

import org.harry.spring.dao.OrderDao;

public class OrderDaoImpl implements OrderDao {
    @Override
    public void save() {
        System.out.println("保存订单成功");
    }
}
