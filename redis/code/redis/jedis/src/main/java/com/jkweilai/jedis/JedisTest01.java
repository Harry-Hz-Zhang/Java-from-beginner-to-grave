package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;

public class JedisTest01 {
    public static void main(String[] args) {
        // 创建一个Jedis连接对象
        Jedis jedis = new Jedis("192.168.48.200", 6379);

        // 设置密码
        jedis.auth("123456");

        // 测试是否能够正常通信
        String result = jedis.ping();
        System.out.println(result);

        // 关闭连接对象
        jedis.close();
    }
}
