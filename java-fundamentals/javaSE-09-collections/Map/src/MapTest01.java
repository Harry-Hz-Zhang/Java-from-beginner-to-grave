/*
    1. Map是以键值对的方式存储元素。
    2. key 和 value 都是引用数据类型，不能存储基本数据类型。
    3. key起主导作用，value是key的附属品。
    4. Map集合的key特点：无序不可重复。

    关于Map接口中常用的方法:
        V put(K key, V value)    向 Map 集合中添加键值对
        void clear()    清空 map 集合
        boolean containsKey(Object key)   判断 map 集合中是否包含某一个 key（底层会调用 equals 方法）
        boolean containsValue(Object value)   判断 map 集合中是否包含某一个 value（底层会调用 equals 方法）
        Set<Map.Entry<K,V>> entrySet()
        V get(Object key)    根据一个 key 获取 value
        boolean isEmpty()    判断一个 map 集合元素数量是否为 0
        Set<K> keySet()
        Map<K,V> of(K k1, V v1, K k2, V v2)   获取一个只能读取的 Map 集合
        V remove(Object key)   跟据 key 删除整个键值对 K-V
        V replace(K key, V value)    根据 key 替换 value
        int size()     获取 Map 集合中键值对的个数
        Collection<V> values()   一次性获取所有的 value
*/

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MapTest01 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("1", "张三");
        map.put("2", "李四");
        map.put("3", "王五");
        map.put("4", "赵6");
        map.put("5", "harry");
        map.put(null, "harry");

        System.out.println(map.size());   // 5

        System.out.println(map.containsKey("1"));   // true
        System.out.println(map.containsKey("5"));   // true

        System.out.println(map.containsValue("harry"));   // true

        System.out.println(map.get("6"));  // null
        System.out.println(map.get("5"));  // harry

        System.out.println(map.get(null));  // harry

        System.out.println("=====================");
        Collection<String> list = map.values();
        for (String s : list) {
            System.out.println(s);
        }
        System.out.println("=====================");

        System.out.println("remove null 之前" + map);
        map.remove(null);
        System.out.println("remove null 之后" + map);

        map.replace("1", "zhz");
        System.out.println(map);

        map.clear();
        System.out.println(map.isEmpty());

        // 只读集合 Map 不可以修改
        var m = Map.of(1, "harry", 2, "hz", 3, "harryhzzhang");
        System.out.println(m);

        /*
            m.put(4, "123");
            m.replace(1, "harry");
            m.remove(1);
         */

    }
}
