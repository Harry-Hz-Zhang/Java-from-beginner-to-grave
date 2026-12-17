import java.util.*;

/**
 *  使用keySet()方法的遍历Map的原理为：
 *      先获得Map集合中所有key对应的Set集合，然后通过迭代器遍历Set集合获得所有的key，
 *      最后再通过Map接口提供的 get() 方法获得对应的value值。
 */
public class MapTest02 {
    public static void main(String[] args) {
        // 实例化 Map 集合
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "harry");
        map.put(2, "hz");
        map.put(3, "hz_");
        // 获取 Map 中所有 key 的 Set 集合
        Set<Integer> set = map.keySet();
        // 通过迭代器，遍历并获得Set集合中的所有元素
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            // 获得Set集合中存储的key，然后通过key获得value值
            var key = iterator.next();
            System.out.println("key: " + key + " value: " + map.get(key));
        }

        // for-each 语法糖
        Set<Integer> ks = map.keySet();   // 获取 所有的 key 组成的 Set 集合
        for (Integer it : ks) {
            System.out.println("key: " + it + " value: " + map.get(it));
        }
    }
}
