import java.util.*;

/**
 *  Map集合的第二种遍历方式：效率较高，使用较多。
 *
 *      Set<Map.Entry<K,V>> entrySet()
 *      获得一个 Set 集合，里面的每一个元素都是 Map.entry 类型的对象
 */
public class MapTest03 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("111111111X", "张三");
        map.put("111111122X", "李四");
        map.put("111112211X", "王五");
        map.put("111110011X", "赵六");
        map.put("1111111100", "张飞");

        // 遍历Map集合
        Set<Map.Entry<String, String>> entrySet = map.entrySet();
        // 遍历 set 集合就是遍历 map 集合

        Iterator<Map.Entry<String, String>> it = entrySet.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> e = it.next();
            System.out.println(e);

            // 直接通过 entry 对象获得 key - value
            String k = e.getKey(), v = e.getValue();
            System.out.println(k + ":" + v);
        }

        // for-each 语法糖
        for (var i : entrySet) {
            String key = i.getKey(), value = i.getValue();
            System.out.println(key + ":" + value);
        }
    }
}
