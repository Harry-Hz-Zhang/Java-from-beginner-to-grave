package com.jkweilai.rabbitmq.work;

import com.jkweilai.rabbitmq.util.ConnectionUtil;
import com.rabbitmq.client.*;

import java.io.IOException;

public class Consumer1 {
    public static void main(String[] args) throws Exception {
        Connection connection = ConnectionUtil.getConnection();
        Channel channel = connection.createChannel();

        DefaultConsumer callback = new DefaultConsumer(channel){
            @Override
            public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties, byte[] body) throws IOException {
                System.out.println("Consumer1:" + new String(body));

                // "Work Queues" 模式要求，收到消息后手动确认
                // 第一个参数：这条消息的"快递单号"（唯一标识）
                // 第二个参数：是否批量确认，false表示只确认这一条
                channel.basicAck(envelope.getDeliveryTag(), false);
            }
        };

        // 声明队列（为什么要在消费端声明队列？因为消费端要从这个队列进行消费，如果启动消费端的时候生产者端一次也没有运行过，需要写下面这一行代码）
        //channel.queueDeclare("work_queues",true, false, false, null);

        // 对于消费竞争模式来说，必须手动调用这个方法，用来完成一次只能消费1个消息。
        // "Work Queues" 模式：我一次只能消费1条消息。
        channel.basicQos(1);

        // 注册回调函数，开始消费
        // "Work Queues" 模式要求第二个参数是false。要求是手动确认，不能自动确认。
        channel.basicConsume("work_queues", false, callback);
    }
}