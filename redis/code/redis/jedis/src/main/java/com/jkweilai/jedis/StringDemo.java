package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

import java.util.concurrent.TimeUnit;

/**
 * 操作string类型。
 */
public class StringDemo {
    public static void main(String[] args) {
        // 创建Jedis对象，建立连接
        Jedis jedis = new Jedis("192.168.48.200", 6379);
        // 设置密码
        jedis.auth("123456");
        // set
        jedis.set("name", "zhangsan");
        // get
        String name = jedis.get("name");
        System.out.println(name);
        // 设置数据的过期时间
        // ex 就是 expire（设置过期时间）
        jedis.setex("password", 10, "admin123");
        String password = jedis.get("password");
        System.out.println(password);
        // 休眠11S
        try {
            TimeUnit.SECONDS.sleep(11);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        password = jedis.get("password");
        System.out.println(password);
        // 操作数字
        jedis.set("count", "100");
        jedis.incr("count");
        String count = jedis.get("count");
        System.out.println(count); // 101
        // 关闭
        jedis.close();
    }
}

