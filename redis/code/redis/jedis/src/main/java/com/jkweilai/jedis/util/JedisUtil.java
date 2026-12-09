package com.jkweilai.jedis.util;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.Protocol;

public class JedisUtil {
    // 连接池
    private static JedisPool jedisPool;

    // 类加载时初始化连接池
    static {
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(100);
        config.setMaxIdle(50);
        config.setTestOnBorrow(true);
        // Protocol.DEFAULT_TIMEOUT 是 Jedis 客户端连接 Redis 服务器时的默认超时时间（2000 毫秒/2 秒）
        jedisPool = new JedisPool(config, "192.168.48.200", 6379, Protocol.DEFAULT_TIMEOUT, "123456");
    }

    // 从连接池中获取空闲的 Jedis
    public static Jedis getResource() {
        return jedisPool.getResource();
    }

    // 一般整个应用结束的时候（服务器关闭）调用这个方法关闭连接池。
    public static void close(){
        jedisPool.close();
    }

//    public static void main(String[] args) {
//        Jedis jedis = JedisUtil.getResource();
//        String result = jedis.ping();
//        System.out.println(result);
//    }
}
