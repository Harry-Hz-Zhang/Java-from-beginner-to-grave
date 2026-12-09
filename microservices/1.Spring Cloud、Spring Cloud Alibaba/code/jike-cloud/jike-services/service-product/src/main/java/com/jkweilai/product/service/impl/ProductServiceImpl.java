package com.jkweilai.product.service.impl;

import com.jkweilai.product.entity.Product;
import com.jkweilai.product.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product getProductById(String id) {
        System.out.println("getProductById");

        // 正常来说这里需要连接数据库。以下直接模拟数据了。
        Product product = new Product();
        product.setId(id);
        product.setName("华为手机");
        product.setBuyCount(2);
        product.setPrice(new BigDecimal(5000));

        // 模拟迟迟不返回
        /*try {
            Random random = new Random();
            int time = random.nextInt(20);
            System.out.println("阻塞：" + time + "秒");
            // 阻塞。
            //TimeUnit.SECONDS.sleep(time);
            TimeUnit.SECONDS.sleep(11);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }*/

        return product;
    }

}
