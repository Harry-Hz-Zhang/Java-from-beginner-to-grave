package com.jkweilai.jedis;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.net.URI;

// ACL的URI方式访问。
public class JedisURIACLExample {
    public static void main(String[] args) {
        // 单个连接
        //String uriString = "redis://laodu:laodu123@192.168.48.200:6379";
        // 启用SSL，协议变化了。
        String uriString = "rediss://laodu:laodu123@192.168.48.200:6379";
        /*URI uri = URI.create(uriString);
        Jedis jedis = new Jedis(uri);
        String username = jedis.get("username");
        System.out.println(username);*/

        // 连接池
        JedisPoolConfig poolConfig = new JedisPoolConfig();
        /*poolConfig.setMaxTotal(100);
        poolConfig.setMaxIdle(50);*/

        try (JedisPool jedisPool = new JedisPool(poolConfig, URI.create(uriString))) {
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.set("key", "value");
                System.out.println("Get key: " + jedis.get("key"));
            }
        }
    }
}
