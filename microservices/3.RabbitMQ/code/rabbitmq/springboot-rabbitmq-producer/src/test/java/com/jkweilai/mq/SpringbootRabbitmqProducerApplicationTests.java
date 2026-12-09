package com.jkweilai.mq;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;

// 生产者端，我就用单元测试来代替了。
@SpringBootTest
class SpringbootRabbitmqProducerApplicationTests {

    // 注入 RabbitTemplate对象
    @Resource
    private RabbitTemplate rabbitTemplate;

    @Test
    void test01() {
        rabbitTemplate.convertAndSend("exchange.direct.order", "order", "hello rabbit mq!!!");
        //rabbitTemplate.convertAndSend("exchange.direct.order", "order.error", "hello rabbit mq!!!");
    }

    private static final String EXCHANGE_NAME = "exchange.direct.order";
    private static final String ROUTING_KEY = "order";

    @Test
    public void test02(){
        for (int i = 1; i <= 100; i++) {
            rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY, "hello rabbit" + i);
        }
    }

}
