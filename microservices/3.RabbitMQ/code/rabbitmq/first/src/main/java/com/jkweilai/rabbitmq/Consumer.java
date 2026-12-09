package com.jkweilai.rabbitmq;

import com.rabbitmq.client.*;

import java.io.IOException;

public class Consumer {
    public static void main(String[] args) throws Exception{
        ConnectionFactory connectionFactory = new ConnectionFactory();
        connectionFactory.setHost("localhost");
        connectionFactory.setPort(5672);
        connectionFactory.setVirtualHost("/");
        connectionFactory.setUsername("admin");
        connectionFactory.setPassword("123456");

        Connection connection = connectionFactory.newConnection();
        Channel channel = connection.createChannel();

        // 这是消费者对象（它里面的 handleDelivery() 方法就是一个回调方法。）
        // 生产者主动发送消息，是同步调用。
        // 消费者被动接收消息，采用事件驱动模型。
        // 因此需要为消费者指定一个回调方法，当消息到达时自动触发。
        // 以下代码创建消费者
        DefaultConsumer callback = new DefaultConsumer(channel){
            // 参数1: 消费者标识符，用于区分不同的消费者
            // 参数2: 消息的包装信息，包含元数据
            // 参数3: 消息的属性信息，如头信息、优先级等
            // 参数4: 消息体内容，即生产者发送的实际数据
            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                System.out.println("consumerTag:" + consumerTag);
                System.out.println("Exchange:" + envelope.getExchange());
                System.out.println("RoutingKey:" + envelope.getRoutingKey());
                System.out.println("properties:" + properties);
                System.out.println("Content:" + new String(body));
            }
        };

        // 声明队列（为什么要在消费端声明队列？因为消费端要从这个队列进行消费，如果启动消费端的时候生产者端一次也没有运行过，需要写下面这一行代码）
        channel.queueDeclare("simple_queue",true, false, false, null);

        // 注册监听/注册回调
        // 参数1: 要监听的队列名称
        // 参数2: 是否自动确认消息，true表示消费者收到后RabbitMQ立即从队列删除该消息
        // 参数3: 消费者对象，用于处理接收到的消息（即包含handleDelivery方法的回调对象）
        // 这个代码的作用是：注册回调。
        channel.basicConsume("simple_queue", true, callback);

    }
}
