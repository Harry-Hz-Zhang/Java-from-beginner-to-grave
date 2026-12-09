package com.jkweilai.mq.listener;

import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Component
public class MyMessageListener {

    public static final String QUEUE_NAME = "queue.order";

    /*@RabbitListener(queues = {QUEUE_NAME})
    public void processMessage(String dataString, Message message, Channel channel) throws IOException {

        // 通过 message 获取 deliveryTag（可以看做是消息的唯一标识：身份证号）
        // 队列要用这个身份证号，队列根据身份证号获取该消息，进行后续操作（例如：删除消息）。
        long deliveryTag = message.getMessageProperties().getDeliveryTag();
        try {
            System.out.println("消费端收到消息:" + dataString + "，正在处理消息，处理核心业务.....");

            // 模拟异常
            //int i = 10 / 0;

            // 返回ACK的操作
            // 第一个参数是：消息的唯一标识。
            // 第二个参数是multiple：true表示支持多项操作。false表示不支持多项操作。啥意思？
            // 返回ACK后，消息队列会删除消息
            // 如果multiple为true表示将当前消息以及小于deliveryTag的消息都删除。
            // 如果multiple为false表示只将当前消息删除。（多数情况设置为false。）
            channel.basicAck(deliveryTag, false);
        } catch (Exception e) {

            // false：表示该消失是首次投递的消息。
            // true：表示该消息不是首次投递的消息，已经重试过了。
            Boolean redelivered = message.getMessageProperties().getRedelivered();

            // 出现异常就代表消费失败了。
            // 返回NACK的操作
            if(redelivered){
                // 告警或通知运维等人员
                System.out.println("你已经重试过一次了，还是失败，我给运维人员打电话吧！！！");
                channel.basicNack(deliveryTag, false, false);
            }else{
                // 返回队列重新消费。（由于你是第一次，再给你一次重试的机会）
                System.out.println("看在你是初犯，给你一次重试的机会。");
                channel.basicNack(deliveryTag, false, true);
            }
        }
    }*/


    @RabbitListener(queues = {QUEUE_NAME})
    public void processMessagePrefetch(String dataString, Message message, Channel channel) throws IOException {
        try {
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("消费端接收到消息：" + dataString);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }


    // 常量（正常队列）
    public static final String QUEUE_NORMAL = "queue.normal.video";
    // 监听正常队列
    @RabbitListener(queues = {QUEUE_NORMAL})
    public void processMessageNormal(String dataString, Message message, Channel channel) throws IOException {
        // 消费端拒收消息（拒收正常队列发过来的消息。看看消息会不会到死信队列）
        System.out.println("消息接收到了，但是我拒绝了");
        //channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, false);
        // 或者也可以调用 basicReject 方法。可以少写一个参数。
        channel.basicReject(message.getMessageProperties().getDeliveryTag(), false);
    }

    // 常量（死信队列）
    public static final String QUEUE_DEAD_LETTER = "queue.dead.letter.video";
    // 监听死信队列
    @RabbitListener(queues = {QUEUE_DEAD_LETTER})
    public void processMessageDead(String dataString, Message message, Channel channel) throws IOException {
        System.out.println("我是监听死信的，我接收到了死信：" + dataString);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }



    public static final String QUEUE_DELAY =  "queue.delay";
    // 监听延迟队列
    @RabbitListener(queues = {QUEUE_DELAY})
    public void processMessageDelay(String dataString, Message message, Channel channel) throws IOException {
        System.out.println(dataString);
        System.out.println("系统当前时间：" + new SimpleDateFormat("HH:mm:ss").format(new Date()));
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }


    // 常量
    public static final String QUEUE_PRIORITY = "queue.priority";

    // 监听优先级队列
    @RabbitListener(queues = {QUEUE_PRIORITY})
    public void processMessagePriority(String dataString, Message message, Channel channel) throws IOException {
        System.out.println(dataString);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
    }

}
