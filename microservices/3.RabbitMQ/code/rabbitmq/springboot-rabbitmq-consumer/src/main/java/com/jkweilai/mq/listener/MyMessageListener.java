package com.jkweilai.mq.listener;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

// 消费者端的核心代码：注册一个监听器。它来监听某个队列。队列中有消息了，监听器监听到之后，进行消费。
@Component // 纳入IoC容器的管理。
public class MyMessageListener {

    // 注册监听，当有生产者向 queue.order 发送消息之后，onMessage方法就会被自动调用。
    // 消费者监听 queue.order 队列。
    /*@RabbitListener(queues = "queue.order")
    public void onMessage(String messageBody, Message message, Channel channel) {}*/

    // 交换机
    private static final String EXCHANGE_NAME = "exchange.direct.order";

    // 队列
    private static final String QUEUE_NAME = "queue.order";

    // 路由键
    private static final String ROUTING_KEY = "order";

    // 在消费者端完成了：用路由键，将 交换机 和 队列绑定在一起。
    // 这个过程其实也可以在生产者完成。
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(value = QUEUE_NAME, durable = "true"),
            exchange = @Exchange(value = EXCHANGE_NAME),
            key = ROUTING_KEY)
    )
    public void onMessage(String messageBody, Message message, Channel channel) {
        // String messageBody 消息正文
        // Message message 完整消息，包含消息头等
        // Channel channel 信道
        System.out.println("消费者端消费了消息：" + messageBody);
    }

}
