package com.jkweilai.rabbitmq.topic;

import com.jkweilai.rabbitmq.util.ConnectionUtil;
import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

// 1.创建交换机（指定交换机类型）
// 2.创建队列
// 3.使用 模糊路由键 绑定交换机和队列
// 4.发消息的时候指定交换机和具体的路由键
public class Producer {
    public static void main(String[] args) throws Exception {
        Connection connection = ConnectionUtil.getConnection();
        Channel channel = connection.createChannel();

        // 创建交换机
        String exchangeName = "topic_exchange";
        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.TOPIC, true, false, false, null);

        // 创建两个队列
        String queueName1 = "topic_queue1";
        String queueName2 = "topic_queue2";
        channel.queueDeclare(queueName1, true, false, false, null);
        channel.queueDeclare(queueName2, true, false, false, null);

        // 交换机 + 队列1 + bindingKey(主题Key/模糊Key)
        // 需求：所有error级别的日志都插入到数据库。order系统的日志都插入到数据库。
        channel.queueBind(queueName1, exchangeName, "#.error");
        channel.queueBind(queueName1, exchangeName, "order.*");
        // 交换机 + 队列2 + bindingKey(主题Key/模糊Key)
        channel.queueBind(queueName2, exchangeName, "*.*");

        // 发送消息时指定路由键（routingKey）
        //channel.basicPublish(exchangeName, "order.info", null, "2025-10-10 20:20:10 [INFO] 生成订单".getBytes());
        //channel.basicPublish(exchangeName, "goods.info", null, "2025-10-10 20:20:10 [INFO] 商品入库".getBytes());
        channel.basicPublish(exchangeName, "goods.error", null, "2025-10-10 20:20:10 [ERROR] 商品保存失败".getBytes());

        // 释放资源
        channel.close();
        connection.close();
    }
}
