package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

import java.util.List;

/**
 * List有序列表
 */
public class ListDemo {
    public static void main(String[] args) {
        // 创建Jedis对象，建立连接
        Jedis jedis = new Jedis("192.168.48.200", 6379);
        // 设置密码
        jedis.auth("123456");

        // 1.左压
        jedis.lpush("names", "zhangsan", "lisi", "wangwu");

        // 2.右压
        jedis.rpush("names", "zhangsan", "lisi", "wangwu");

        // 3.取长度
        long len = jedis.llen("names");
        System.out.println("长度：" + len); // 6

        // 4.取范围
        List<String> names = jedis.lrange("names", 0, -1);
        names.forEach(System.out::println);

        // 5.右弹出
        String name = jedis.rpop("names");
        System.out.println("右弹出的数据：" + name); // wangwu

        // 6.取长度
        len = jedis.llen("names");
        System.out.println("长度：" + len); // 5

        // 关闭
        jedis.close();
    }
}