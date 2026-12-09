package com.jkweilai.jedis;

import redis.clients.jedis.*;

public class JedisPoolACLExample {

    public static void main(String[] args) {
        String username = "laodu";  // 或你的自定义ACL用户
        String password = "laodu123";

        // 1. 配置连接池
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(10);  // 最大连接数
        poolConfig.setMaxIdle(5);    // 最大空闲连接
        poolConfig.setMinIdle(1);    // 最小空闲连接

        // 2. 使用 DefaultJedisClientConfig 配置 ACL
        JedisClientConfig jedisClientConfig = DefaultJedisClientConfig.builder()
                .user(username)
                .password(password)
                .timeoutMillis(5000)
                .build();

        // 3. 创建连接池
        try (JedisPool jedisPool = new JedisPool(poolConfig, new HostAndPort("192.168.48.200", 6379), jedisClientConfig);) {
            // 4. 从连接池获取连接
            try (Jedis jedis = jedisPool.getResource()) {
                System.out.println("Ping: " + jedis.ping());
                jedis.set("key", "value");
                System.out.println("Get key: " + jedis.get("key"));
            }
        }
    }
}