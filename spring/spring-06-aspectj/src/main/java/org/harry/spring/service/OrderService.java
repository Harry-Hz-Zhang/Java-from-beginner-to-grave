package org.harry.spring.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    // 目标方法
    public void generate(){
        System.out.println("订单已生成！");
        if (true) {
            throw  new RuntimeException("异常");
        }
    }
}
