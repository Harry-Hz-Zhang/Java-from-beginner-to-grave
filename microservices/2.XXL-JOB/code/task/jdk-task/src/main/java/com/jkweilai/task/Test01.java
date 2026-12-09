package com.jkweilai.task;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

// jdk最原始的定时任务
// Timer + TimerTask
// 缺点：同步的，非异步方式。
public class Test01 {
    public static void main(String[] args) {
        // 创建定时器
        Timer timer = new Timer();

        // 只执行一次的任务
        // 延迟1秒后执行，只执行一次
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("执行一次任务 - " + new Date());
            }
        }, 1000);

        // 按照周期性执行
        // 延迟2秒后执行，之后每隔3秒重复执行
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                System.out.println("重复执行任务 - " + new Date());
            }
        }, 2000, 3000);
    }
}
