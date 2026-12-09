package com.jkweilai.xxljobdemo.job;

import com.jkweilai.xxljobdemo.entity.UserMobilePlan;
import com.jkweilai.xxljobdemo.mapper.UserMobilePlanMapper;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class SimpleXxlJob {

    // JobHandler（工作处理器。）
    @XxlJob("demoJobHandler1")
    public void demoJobHandler1() throws Exception{
        System.out.println("【1】执行定时任务，执行时间：" + new Date());
    }

    // JobHandler（工作处理器。）
    @XxlJob("demoJobHandler2")
    public void demoJobHandler2() throws Exception{
        System.out.println("【2】执行定时任务，执行时间：" + new Date());
    }

    private final UserMobilePlanMapper userMobilePlanMapper;

    @XxlJob("sendMsgHandler")
    public void sendMsgHandler(){

        // 获取分片的总数，以及当前分片的索引
        /*int shardTotal = XxlJobHelper.getShardTotal();
        int shardIndex = XxlJobHelper.getShardIndex();
        System.out.println("分片总数：" + shardTotal + ", 当前分片的索引：" + shardIndex);*/

        /*// 查询所有用户
        List<UserMobilePlan> userMobilePlans = userMobilePlanMapper.selectAll();

        System.out.println("任务开始时间：" + new Date() + "，要处理的任务数量：" + userMobilePlans.size());

        long begin = System.currentTimeMillis();

        userMobilePlans.forEach(item -> {
            try {
                // 模拟发送短信的动作
                TimeUnit.MICROSECONDS.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        System.out.println("任务结束时间：" + new Date());

        long end = System.currentTimeMillis();

        System.out.println("任务耗时：" + (end - begin) + "毫秒");*/


        // 分片总数
        int shardTotal = XxlJobHelper.getShardTotal();
        // 分片索引
        int shardIndex = XxlJobHelper.getShardIndex();

        // 查询数据
        List<UserMobilePlan> userMobilePlans = null;
        if(shardTotal == 1) {
            userMobilePlans = userMobilePlanMapper.selectAll();
        }else{
            userMobilePlans = userMobilePlanMapper.selectByMod(shardIndex, shardTotal);
        }

        // 处理数据
        System.out.println("开始执行任务时间：" + new Date() + "，需要处理的数据总量：" + userMobilePlans.size());
        long begin = System.currentTimeMillis();
        userMobilePlans.forEach(item -> {
            try {
                TimeUnit.MICROSECONDS.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        System.out.println("结束执行任务时间：" + new Date());
        long end = System.currentTimeMillis();
        System.out.println("处理任务总耗时" + (end - begin) + "毫秒");
    }

}