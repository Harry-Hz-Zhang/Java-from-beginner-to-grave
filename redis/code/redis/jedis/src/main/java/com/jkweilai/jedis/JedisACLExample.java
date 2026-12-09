package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisClientConfig;
import redis.clients.jedis.DefaultJedisClientConfig;

public class JedisACLExample {
    public static void main(String[] args) {
        // Redis 7 + ACL 需要 username + password
        String username = "laodu";  // Redis 默认用户是 "default"，也可能是你自定义的
        String password = "laodu123";

        // 使用 DefaultJedisClientConfig 配置
        JedisClientConfig config = DefaultJedisClientConfig.builder()
                .user(username)  // ACL 用户名
                .password(password)  // ACL 密码
                .timeoutMillis(5000)  // 超时时间
                .build();

        try (Jedis jedis = new Jedis("192.168.48.200", 6379, config)) {
            // 测试连接
            System.out.println("Ping: " + jedis.ping());

            // 执行命令
            jedis.set("key", "value");
            System.out.println("Get key: " + jedis.get("key"));
        }
    }
}