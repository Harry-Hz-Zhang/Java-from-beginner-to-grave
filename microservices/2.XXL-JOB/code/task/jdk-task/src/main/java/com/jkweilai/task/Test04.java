package com.jkweilai.task;

import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Test04 {
    public static void main(String[] args) {
        // 获取一个专门执行任务的线程池。
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

        // 任务1
        executor.schedule(() -> {
            System.out.println("阻塞任务开始：" + new Date());
            try {
                Thread.sleep(1000 * 10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("阻塞任务结束：" + new Date());
        }, 1, TimeUnit.SECONDS);

        // 任务2
        executor.schedule(() -> {
            System.out.println("普通任务：" + new Date());
        }, 1, TimeUnit.SECONDS);
    }
}
