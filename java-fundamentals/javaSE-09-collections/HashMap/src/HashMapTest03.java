import java.util.HashMap;
import java.util.Map;

/**
 * 1. HashMap集合的默认初始化容量：16（是2的4次幂）
 * 2. 但是，调用HashMap集合的无参数构造方法时，table没有初始化，是null。
 * 3. 当第一次调用 HashMap 集合的put方法时，会创建一个长度为 16的Node[]数组，完成 table 初始化。（Node[] table）
 * 4. HashMap集合底层的“Node[] table”的长度会一直保持在2的整数幂。
 *    即使你给定的初始化容量不是2的整数幂，他也会自动调整成2的整数幂。
 */
public class HashMapTest03 {
    public static void main(String[] args) {

        // 调用无参数构造方法，底层会自动使用默认的初始化容量：16
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "张三");

        // 调用带参数的构造方法，来给定初始化容量。
        Map<Integer, String> map2 = new HashMap<>(1000);
        // 实际上是 1024


    }
}
