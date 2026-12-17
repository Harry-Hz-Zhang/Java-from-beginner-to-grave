package com.harry;

// 继续测试 HashMap 集合的 key 的特点：无序不可重复
//

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapTest02 {
    public static void main(String[] args) {
        Map<User, String> map = new HashMap<>();

        // 从业务角度出发，也不应该发生重复
        // 因为不应该重复的
        User user1 = new User("张三", 20);
        User user2 = new User("张三", 20);
        User user3 = new User("张三", 20);
        User user4 = new User("张三", 20);
        User user5 = new User("张三", 20);

        map.put(user1, "1");
        map.put(user2, "2");
        map.put(user3, "3");
        map.put(user4, "4");
        map.put(user5, "5");

        Set<Map.Entry<User, String>> s = map.entrySet();

        for (var i : s) {
            User u = i.getKey();
            String v = i.getValue();

            System.out.println(u + " => " + v);
        }

    }
}
