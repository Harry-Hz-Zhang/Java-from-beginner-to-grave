package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisClientConfig;
import redis.clients.jedis.DefaultJedisClientConfig;

public class JedisSSLACLExample {
    public static void main(String[] args) {
        String username = "laodu";
        String password = "laodu123";

        JedisClientConfig config = DefaultJedisClientConfig.builder()
                .user(username)
                .password(password)
                .ssl(true)  // 启用SSL之后，代码中要添加这一行（如果采用URI的方式，开头协议要写为：rediss://）
                .build();

        try (Jedis jedis = new Jedis("192.168.48.200", 6379, config)) {
            System.out.println("Ping: " + jedis.ping());
        }
    }
}