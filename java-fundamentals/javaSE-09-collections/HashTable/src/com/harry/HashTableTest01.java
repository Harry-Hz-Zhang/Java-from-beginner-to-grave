package com.harry;

import java.util.Enumeration;
import java.util.Hashtable;

/**
 * 1. Hashtable底层也是一个哈希表，和HashMap相同。
 * 2. Hashtable底层方法上都带有 synchronized关键字，线程安全的，效率较低，使用较少。（因为JUC提供了更好的方案）
 * 3. Hashtable 默认初始化容量是 11，同样 0.75
 * 4. 这里的 key 和 value 不能是 null，但是 HashMap 可以是 null
 */
public class HashTableTest01 {
    public static void main(String[] args) {
        /**
         * public synchronized Enumeration<K> keys()	    获得所有key的迭代器
         * public synchronized Enumeration<V> elements()	获得所有value的迭代器
         * boolean hasMoreElements();	                    判断迭代器中是否还有下一个元素
         * E nextElement();	                                返回迭代的下一个元素，并把指针向后移动一位
         */

        // 创建Hashtable对象
        Hashtable<String, String> ht = new Hashtable<String, String>();
        // 添加键值对
        ht.put("cn", "China");
        ht.put("jp", "Japan");
        ht.put("us", "America");

        // 遍历所有的key，keys()方法类似于keySet()方法
        Enumeration<String> keys = ht.keys();
        while(keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println(key + "-->" + ht.get(key));
        }
        // 遍历所有的value，elements()方法类似于values()方法
        Enumeration<String> elements = ht.elements();
        while(elements.hasMoreElements()) {
            String element = elements.nextElement();
            System.out.println("value: " + element);
        }


    }
}
