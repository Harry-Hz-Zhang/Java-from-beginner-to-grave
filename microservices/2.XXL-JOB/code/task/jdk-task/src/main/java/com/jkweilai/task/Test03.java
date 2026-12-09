package com.jkweilai.task;

import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Test03 {
    public static void main(String[] args) {
        // ExecutorService 是JUC包提供的线程池
        // ScheduledExecutorService 是JUC包提供的专门负责任务调度的线程池（ScheduledExecutorService 是 ExecutorService的子类。）
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);

        // 延迟3秒后执行
        executor.schedule(() -> {
            System.out.println("延迟执行任务 - " + new Date());
        }, 3, TimeUnit.SECONDS);

        // 延迟5秒后执行，之后每隔2秒重复执行
        executor.scheduleAtFixedRate(() -> {
            System.out.println("定期执行任务 - " + new Date());
        }, 5, 2, TimeUnit.SECONDS);
    }
}