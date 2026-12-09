package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

import java.util.HashMap;
import java.util.Map;

/**
 * hash类型。
 */
public class HashDemo {
    public static void main(String[] args) {
        // 创建Jedis对象，建立连接
        Jedis jedis = new Jedis("192.168.48.200", 6379);
        // 设置密码
        jedis.auth("123456");

        // 1.存
        jedis.hset("user:110", "name", "jack");
        jedis.hset("user:110", "age", "20");
        jedis.hset("user:110", "phone", "12345645685");

        // 创建Map集合
        Map<String,String> userMap = new HashMap<>();
        userMap.put("sex", "f");
        userMap.put("id", "110");

        jedis.hmset("user:110", userMap);

        // 2.取
        String phone = jedis.hget("user:110", "phone");
        System.out.println("phone:" + phone);

        // 3.取所有
        Map<String, String> map = jedis.hgetAll("user:110");
        System.out.println(map);

        // 4.根据field删除
        jedis.hdel("user:110", "phone");

        // 5.查看map中的键值对个数
        long len = jedis.hlen("user:110");
        System.out.println("键值对个数：" + len);

        // 关闭
        jedis.close();
    }
}