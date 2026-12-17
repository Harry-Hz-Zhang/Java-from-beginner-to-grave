import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * 1. TreeMap底层是一个红黑树。
 * 2. TreeMap的key可以自动排序（自动按照大小顺序排列）
 * 3. 下面的程序中的 Key 类型是 Integer，所以是可以排序的
 */
public class TreeMapTest01 {
    public static void main(String[] args) {

        // 创建TreeMap集合
        SortedMap<Integer, String> sortedMap = new TreeMap<>();

        // 存储元素
        sortedMap.put(1, "张三");
        sortedMap.put(10, "李四");
        sortedMap.put(2, "王五");
        sortedMap.put(7, "赵六");

        // 遍历
        Set<Map.Entry<Integer, String>> entries = sortedMap.entrySet();
        for (Map.Entry<Integer, String> entry : entries) {
            Integer key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + ":" + value);
        }
    }
}
