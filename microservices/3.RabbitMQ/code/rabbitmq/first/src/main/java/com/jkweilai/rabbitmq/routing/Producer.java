package com.jkweilai.rabbitmq.routing;

import com.jkweilai.rabbitmq.util.ConnectionUtil;
import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

// 1.创建交换机（指定交换机类型）
// 2.创建队列
// 3.使用路由键绑定交换机和队列
// 4.发送消息时指定交换机+路由键
public class Producer {
    public static void main(String[] args) throws Exception {
        Connection connection = ConnectionUtil.getConnection();
        Channel channel = connection.createChannel();

        // 创建交换机
        String exchangeName = "direct_exchange";
        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.DIRECT, true, false, false, null);

        // 创建两个队列
        String queueName1 = "direct_queue1";
        String queueName2 = "direct_queue2";
        channel.queueDeclare(queueName1, true, false, false, null);
        channel.queueDeclare(queueName2, true, false, false, null);

        // 给第一个队列绑定1个路由键。(1个bindingKey)
        channel.queueBind(queueName1, exchangeName, "info");

        // 给第二个队列绑定3个路由键。(3个bindingKey)
        channel.queueBind(queueName2, exchangeName, "info");
        channel.queueBind(queueName2, exchangeName, "error");
        channel.queueBind(queueName2, exchangeName, "warning");

        // 发送消息
        String msg = "2025-10-10 20:20:10 [INFO] 账户A向账户B转账10000.0元";
        // 发送消息时指定路由键（routingKey）
        channel.basicPublish(exchangeName, "error", null, msg.getBytes());

        // 释放资源
        channel.close();
        connection.close();
    }
}
