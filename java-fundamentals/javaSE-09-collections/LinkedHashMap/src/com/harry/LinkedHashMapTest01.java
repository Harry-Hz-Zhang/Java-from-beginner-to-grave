package com.harry;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 *  LinkedHashMap 中的节点继承自 HashMap.Node，升级为 Entry，增加了 before 和 after 两个指针，用于维护双向链表。
 *  所以从 HashMap 的 4 个属性（hash、key、value、next）变成了 6 个属性（再加上 before、after）。
 *
 *  Entry extends Node {
 *     // 继承的4个：hash, key, value, next
 *     Entry before;  // 前驱指针（双向链表）
 *     Entry after;   // 后继指针（双向链表）
 * }
 */
public class LinkedHashMapTest01 {
    public static void main(String[] args) {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("111111111X", "张三");
        map.put("111111122X", "李四");
        map.put("111112211X", "王五");
        map.put("111110011X", "赵六");
        map.put("1111111100", "张飞");

//        // 获得key的迭代器
//        Iterator<String> iterator = map.keySet().iterator();
//        while (iterator.hasNext()) {
//            // 获取key值
//            String key = iterator.next();
//            // 输出key和value
//            System.out.println("key：" + key + "value：" + map.get(key));
//        }

        Set<Map.Entry<String, String>> s = map.entrySet();
        for (var e : s) {
            String k = e.getKey(), v = e.getValue();
            System.out.println(k + " -> " + v);
        }
    }
}
