import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/*
    HashMap 的集合中的 key 有一个特点，无序不可重复
        第一种情况是： key 使用 jdk 内置的类型

        底层是如何实现不可重复的呢？
            使用了 key 的 hashCode + equals 的方法
 */

public class HashMapTest01 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("111111111X", "张三");
        map.put("111111122X", "李四");
        map.put("111112211X", "王五");
        map.put("111110011X", "赵六");
        map.put("1111111100", "张飞");
        map.put("1111111100", "harry");  // 这里就会被覆盖掉 张飞 的value

        Set<Map.Entry<String, String>> s = map.entrySet();
        for (Map.Entry<String, String> i : s) {
            String v = i.getValue(), k = i.getKey();
        }


    }
}
