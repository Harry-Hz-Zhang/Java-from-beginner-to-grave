package com.jkweilai.task;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class Test02 {
    public static void main(String[] args) {
        // 一个Timer对象
        Timer timer = new Timer();

        // 任务1
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("阻塞开始" + new Date());
                // 阻塞
                try {
                    Thread.sleep(1000 * 10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("阻塞结束" + new Date());
            }
        }, 1000);

        // 任务2
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("普通任务" + new Date());
            }
        }, 1000);
    }
}
