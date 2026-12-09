package com.jkweilai.mq;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
class RabbitmqTxApplicationTests {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    // 常量
    public static final String EXCHANGE_TX = "exchange.tx";
    public static final String ROUTING_KEY_TX = "routing.key.tx";

    // 先测试没有事务的情况
    @Test
    void test01() {
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 1");
        System.out.println(10/0);
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 2");
    }

    // 再测试有事务控制的情况
    @Test
    @Transactional
    @Rollback(true) // 手动回滚
    void test02() {
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 1~");
        System.out.println(10/0);
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 2~");
    }


    // 最终测试没有异常的情况，看看事务是否能够提交。
    @Test
    @Transactional
    @Rollback(false) // 在单元测试中，单元测试方法有一个特点：就算事务成功后，也不会提交，因此要在这里设置为 @Rollback(false)，表示事务成功后提交。
    void test03() {
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 1~~");
        rabbitTemplate.convertAndSend(EXCHANGE_TX, ROUTING_KEY_TX, "hello rabbit 2~~");
    }

}
