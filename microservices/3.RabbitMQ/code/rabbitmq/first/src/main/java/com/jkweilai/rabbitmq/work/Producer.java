package com.jkweilai.rabbitmq.work;

import com.jkweilai.rabbitmq.util.ConnectionUtil;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

public class Producer {
    public static void main(String[] args)throws Exception {
        Connection connection = ConnectionUtil.getConnection();
        Channel channel = connection.createChannel();

        // 声明队列
        channel.queueDeclare("work_queues", true, false, false, null);

        // 发送消息
        for (int i = 1; i <= 10; i++) {
            String msg = "work_queues " + i;
            // 没有指定交换机，仍然使用的是默认交换机。
            // 路由键就是队列的名字：work_queues
            channel.basicPublish("", "work_queues", null, msg.getBytes());
        }

        // 释放资源
        channel.close();
        connection.close();
    }
}