package com.jkweilai.jedis;

import com.jkweilai.jedis.util.JedisUtil;
import redis.clients.jedis.Jedis;

public class JedisUtilTest {
    public static void main(String[] args) {
        try(Jedis jedis = JedisUtil.getResource()){
            jedis.set("username","jack");
            String username = jedis.get("username");
            System.out.println(username);
        }
    }
}
