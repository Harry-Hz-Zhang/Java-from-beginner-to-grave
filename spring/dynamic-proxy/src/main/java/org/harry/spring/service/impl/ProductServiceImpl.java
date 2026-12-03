package org.harry.spring.service.impl;

import org.harry.spring.common.ProxyUtil;
import org.harry.spring.service.ProductService;

import java.util.concurrent.TimeUnit;

public class ProductServiceImpl implements ProductService {
    @Override
    public String getProduct() {
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "iphone";
    }

    @Override
    public void removeById() {
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("正在删除商品...");
    }
}
