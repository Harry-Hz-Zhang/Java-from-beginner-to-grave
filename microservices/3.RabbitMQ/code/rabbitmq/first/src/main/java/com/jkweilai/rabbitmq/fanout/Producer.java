package com.jkweilai.rabbitmq.fanout;

import com.jkweilai.rabbitmq.util.ConnectionUtil;
import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

// 生产者端
// 1.创建交换机
// 2.创建队列
// 3.使用路由键：将交换机和队列绑定在一起。
// 4.当生产者发送消息的时候，需要指定两个重要参数：第一个：交换机  第二个：路由键。
public class Producer {
    public static void main(String[] args) throws Exception {
        Connection connection = ConnectionUtil.getConnection();
        Channel channel = connection.createChannel();


        // 声明交换机
        String exchangeName = "fanout_exchange";
        /*
            exchangeName - 交换机的名称标识符
            BuiltinExchangeType.FANOUT - 交换机类型为广播模式（消息发送给所有绑定队列）
            true - 交换机持久化（服务器重启后仍然存在）
            false - 不自动删除交换机（没有消费者时不会自动删除）
            false - 不是内部交换机（内部交换机：只能被其他交换机路由消息，不能被客户端直接发布消息）
            null - 无额外参数（用于高级配置）
         */
        channel.exchangeDeclare(exchangeName, BuiltinExchangeType.FANOUT, true, false, false, null);


        // 声明队列1、队列2
        String queueName1 = "fanout_queue1";
        String queueName2 = "fanout_queue2";
        channel.queueDeclare(queueName1, true, false, false, null);
        channel.queueDeclare(queueName2, true, false, false, null);


        // 交换机绑定队列
        // 第三个参数是指定路由键的，但由于是Fanout交换机，不需要指定路由键，因此空字符串就行。
        channel.queueBind(queueName1, exchangeName, "");
        channel.queueBind(queueName2, exchangeName, "");


        // 发消息
        String body = "2025-10-11 12:20:32 User.selectById(#id) invoked";
        /*
            exchangeName - 指定要发布消息的交换机名称
            "" - 路由键为空字符串（在FANOUT模式下路由键被忽略）
            null - 不使用消息属性（如优先级、过期时间等高级设置）
            body.getBytes() - 消息内容转换为字节数组进行传输
         */
        channel.basicPublish(exchangeName, "", null, body.getBytes());


        // 释放资源
        channel.close();
        connection.close();
    }
}
