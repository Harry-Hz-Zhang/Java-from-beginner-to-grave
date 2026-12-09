package com.jkweilai.mq;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ProducerHaproxyApplicationTests {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public static final String EXCHANGE_CLUSTER = "exchange.cluster";
    public static final String ROUTING_KEY_CLUSTER = "routing.key.cluster";

    @Test
    public void test() {
        rabbitTemplate.convertAndSend(EXCHANGE_CLUSTER, ROUTING_KEY_CLUSTER, "hello rabbit!");
    }

    public static final String EXCHANGE_QUORUM = "exchange.quorum";
    public static final String ROUTING_KEY_QUORUM = "routing.key.quorum";

    @Test
    public void test09() {
        rabbitTemplate.convertAndSend(EXCHANGE_QUORUM, ROUTING_KEY_QUORUM, "hello rabbit!");
    }
}
