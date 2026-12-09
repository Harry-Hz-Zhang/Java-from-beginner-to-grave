package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

import java.util.List;

/**
 * zset类型
 */
public class SortedSetDemo {
    public static void main(String[] args) {
        // 创建Jedis对象，建立连接
        Jedis jedis = new Jedis("192.168.48.200", 6379);
        // 设置密码
        jedis.auth("123456");
        // 添加
        jedis.zadd("students", 90, "李四");
        jedis.zadd("students", 92, "王五");
        jedis.zadd("students", 89, "赵六");
        jedis.zadd("students", 100, "陈琦");

        // 按照升序取出
        List<String> students = jedis.zrange("students", 0, -1);
        students.forEach(System.out::println);

        // 按照降序取出
        students = jedis.zrevrange("students", 0, -1);
        students.forEach(System.out::println);

        // 获取元素分数
        Double score = jedis.zscore("students", "陈琦");
        System.out.println(score);

        // 关闭
        jedis.close();
    }
}