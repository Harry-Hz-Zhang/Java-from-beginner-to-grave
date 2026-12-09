package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

import java.util.Set;

/**
 * set类型：无序不可重复。
 */
public class SetDemo {
    public static void main(String[] args) {
        // 创建Jedis对象，建立连接
        Jedis jedis = new Jedis("192.168.48.200", 6379);
        // 设置密码
        jedis.auth("123456");

        // 刷新
        jedis.flushAll();

        // 1. 添加成员
        jedis.sadd("names", "jack", "lucy", "tom", "cat");

        // 2. 获取所有成员
        Set<String> names = jedis.smembers("names");
        names.forEach(System.out::println);

        // 3. 删除成员
        jedis.srem("names", "tom", "cat");

        // 4. 获取成员个数
        long card = jedis.scard("names");
        System.out.println("成员个数：" + card);

        // 5. 是否存在这个成员
        boolean isMember = jedis.sismember("names", "tom");
        System.out.println(isMember); // false

        isMember = jedis.sismember("names", "jack");
        System.out.println(isMember); // true

        // 关闭
        jedis.close();
    }
}