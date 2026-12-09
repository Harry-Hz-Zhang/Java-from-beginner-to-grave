package com.jkweilai.mq;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.text.SimpleDateFormat;
import java.util.Date;

@SpringBootTest
class ProducerConfirmApplicationTests {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    // 交换机名称
    public static final String EXCHANGE_NAME = "exchange.direct.order";
    // 路由键
    public static final String ROUTING_KEY = "order";

    @Test
    void test01() {
        // 测试到交换机和队列都成功的情况
        //rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY, "hello rabbit!");
        // 测试发送到交换机失败
        //rabbitTemplate.convertAndSend(EXCHANGE_NAME + "error", ROUTING_KEY, "hello rabbit!");
        // 测试发送到队列失败
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING_KEY + "error", "hello rabbit!");
    }


    public static final String EXCHANGE_TIMEOUT = "exchange.timeout";
    public static final String ROUTING_KEY_TIMEOUT = "routing.key.timeout";
    @Test
    void test02() {
        for (int i = 0; i < 100; i++) {
            rabbitTemplate.convertAndSend(EXCHANGE_TIMEOUT, ROUTING_KEY_TIMEOUT, "hello rabbit " + i);
        }
    }

    @Test
    void test03(){

        /*// 创建一个消息后处理器对象。
        MessagePostProcessor postProcessor = new MessagePostProcessor() {
            // 这个回调函数会自动被调用。
            // 当消息发送到消息队列之后，这个回调函数会被自动调用。（消息后处理器对象）
            // 在这个回调函数中设置这个消息的属性。
            @Override
            public Message postProcessMessage(Message message) throws AmqpException {
                // 设置消息的属性（添加了拦截逻辑：设置属性....）
                message.getMessageProperties().setExpiration(String.valueOf(7000));
                // 设置完之后返回设置之后的消息对象。
                return message;
            }
        };*/

        // 使用lambda表达式
        rabbitTemplate.convertAndSend(EXCHANGE_TIMEOUT, ROUTING_KEY_TIMEOUT, "hello rabbit ", (message -> {
            // 在消息后处理器当中设置消息的属性。
            message.getMessageProperties().setExpiration(String.valueOf(7000));
            return message;
        }));


    }


    public static final String EXCHANGE_NORMAL = "exchange.normal.video";
    public static final String ROUTING_KEY_NORMAL = "routing.key.normal";

    @Test
    public void test04(){
        for (int i = 1; i <= 20; i++) {
            rabbitTemplate.convertAndSend(EXCHANGE_NORMAL, ROUTING_KEY_NORMAL, "hello rabbit " + i);
        }
    }


    // 生产端发送一条延迟的消息。
    public static final String EXCHANGE_DELAY = "exchange.delay";
    public static final String ROUTING_KEY_DELAY = "routing.key.delay";

    @Test
    public void test05(){
        // 发送一个延迟消息。（延迟时间在消息后处理器回调方法中设置，设置消息头：setHeader）
        rabbitTemplate.convertAndSend(EXCHANGE_DELAY,
                ROUTING_KEY_DELAY,
                "一条延迟消息：" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()),
                message -> {
                    message.getMessageProperties().setHeader("x-delay", 10000);
                    return message;
                }
        );
    }


    public static final String EXCHANGE_PRIORITY = "exchange.priority";
    public static final String ROUTING_KEY_PRIORITY = "routing.key.priority";
    @Test
    public void test06(){
        // 最后一个参数是消息后处理器，使用消息后处理器来设置消息的优先级。
        rabbitTemplate.convertAndSend(EXCHANGE_PRIORITY, ROUTING_KEY_PRIORITY, "hello rabbit 1", message -> {
            // x-max-priority:10 最高优先级我设置的是10，因此优先级不要超范围。
            message.getMessageProperties().setPriority(1);
            return message;
        });
    }
    @Test
    public void test07(){
        rabbitTemplate.convertAndSend(EXCHANGE_PRIORITY, ROUTING_KEY_PRIORITY, "hello rabbit 2", message -> {
            message.getMessageProperties().setPriority(2);
            return message;
        });
    }
    @Test
    public void test08(){
        rabbitTemplate.convertAndSend(EXCHANGE_PRIORITY, ROUTING_KEY_PRIORITY, "hello rabbit 3", message -> {
            message.getMessageProperties().setPriority(3);
            return message;
        });
    }

}
