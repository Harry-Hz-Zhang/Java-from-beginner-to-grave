import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/*
    如果TreeMap集合的key是自定义的类型，可以排序吗？
        可以，几种实现方案？
            两种：
                第一种：让自定义key实现 Comparable接口，实现compareTo方法，编写比较规则。
                第二种：在创建TreeMap集合时，给TreeMap集合传递一个比较器，比较器实现 java.util.Comparator接口，实现compare方法，编写比较规则。

    TreeMap和HashMap用法大致相同，而HashMap和TreeMap的区别如下：
        1. HashMap是key无序的(key可以为null)，而TreeMap是key有序的（key不能为null）。
        2. HashMap效率略高于TreeMap，在需要排序的Map时才选用TreeMap。

    TreeSet 不能存储 null
        因为 TreeSet 集合就是 key，这里的 key 不能是 null，value 可以是 null

    HashTable 和 properties 的 key 都不能是 null
*/
public class TreeMapTest02 {
    public static void main(String[] args) {
        TreeMap<Student, Integer> map = new TreeMap<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.getAge().compareTo(o2.getAge());
            }
        });

        // java.lang.ClassCastException -> java.lang.

        map.put(new Student("harry", 12), 1);
        map.put(new Student("zhz", 13), 2);
        map.put(new Student("Hz", 21), 3);
        map.put(new Student("alice", 1), 4);
        map.put(new Student("bob", 1), 4);

        Set<Map.Entry<Student, Integer>> set = map.entrySet();
        for (var e : set) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
