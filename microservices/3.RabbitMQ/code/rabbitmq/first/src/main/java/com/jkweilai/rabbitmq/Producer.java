package com.jkweilai.rabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

// 生产者端
// 总结一下，以下程序是怎么发送的消息？
// 第一步：消息到达默认交换机(AMQP default)
// 第二步：消息根据路由键 simple_queue 将消息路由到 simple_queue 队列上
public class Producer {
    public static void main(String[] args) throws Exception {

        // 创建连接工厂
        ConnectionFactory connectionFactory = new ConnectionFactory();

        // 设置RabbitMQ服务器的IP和PORT
        connectionFactory.setHost("localhost");
        connectionFactory.setPort(5672);

        // 设置虚拟分组，默认就是 /
        connectionFactory.setVirtualHost("/");

        // 设置用户名和密码
        connectionFactory.setUsername("admin");
        connectionFactory.setPassword("123456");

        // 创建连接
        Connection connection = connectionFactory.newConnection();

        // 创建信道
        Channel channel = connection.createChannel();

        // 声明队列（没有该队列时就创建该队列，如果有这个队列，则直接拿来用。）
        // 参数1: 队列名称，如果不存在则自动创建
        // 参数2: 是否持久化，true（支持持久化）表示队列在RabbitMQ重启后仍然存在
        // 参数3: 是否排他，true表示该队列仅对当前连接可见，false表示该队列对所有的连接可见。
        // 参数4: 是否自动删除，true表示当最后一个消费者断开后队列自动删除，false表示没有消费者再继续监听该队列，队列也不会删除。
        // 参数5: 其他可选参数（如消息TTL、队列长度限制等），null表示使用默认值
        channel.queueDeclare("simple_queue", true, false, false, null);
        // 准备消息
        String msg = "hello, rabbitmq";
        // 发送消息
        // 参数1: 交换机名称，空字符串表示使用默认的(匿名)交换机
        // 参数2: 路由键，对于默认交换机，直接填写目标队列的名称（默认交换机对应的路由键就是队列的名字）
        // 参数3: 消息属性（如优先级、过期时间等），null表示使用默认属性
        // 参数4: 消息体，必须是字节数组格式
        channel.basicPublish("", "simple_queue", null, msg.getBytes());
        System.out.println("已发送消息：" + msg);


        // 关闭信道
        channel.close();
        // 关闭连接
        connection.close();
    }
}
