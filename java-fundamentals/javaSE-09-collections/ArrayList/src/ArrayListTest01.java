import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/*
    阅读 ArrayList 集合的源码。
        1. 阅读属性：
            private static final int DEFAULT_CAPACITY = 10;
                ArrayList 集合默认的初始化容量 10【但是需要注意：这 10 个空间是什么时候开辟的】
            private static final Object[] EMPTY_ELEMENTDATA = {};
            private static final Object[] DEFAULTCAPACITY_EMPTY_ELEMENTDATA = {};
            transient Object[] elementData;
                ArrayList 集合底层就是数组实现的。调用 ArrayList 集合的增删改查方法实际上都是对这个数组中元素的增删改查。
                数组扩容是不需要程序员维护的，底层自动完成。ArrayList 集合封装了数组，对外提供了非常多的便捷方法，提高开发效率。
            private int size;
                ArrayList 集合中实际存储元素的个数。

        2. ArrayList 集合的特点为：查询效率高，修改效率高，末尾元素增删效率高，随机增删效率低，线程不安全。（Vector 是线程安全的）

        3. 关于 ArrayList 集合的构造方法
            通过无参数构造方法可以实例化一个 ArrayList 集合：new ArrayList() 集合时，底层是一个长度为 0 的空数组。
            通过带有初始化容量参数的构造方法实例化一个 ArrayList 集合：new ArrayList(20) 集合时，底层是一个长度为 20 的 Object[] 数组。
            通过带有集合参数的构造方法实例化一个 ArrayList 集合：new ArrayList(names) 集合时，底层会创建一个 names.size() 长度的 Object[] 数组。

        4. 通过 add(e) 方法源码的分析得出这样一个结论：
            在 new ArrayList<>(); 底层是一个长度为 0 的空数组。
            第一次调用 add(e) 方法时，初始化容量为 10，底层会创建一个长度为 10 的 Object[] 数组。

        5. 思考：ArrayList 集合底层数组扩容策略是什么？
            private Object[] grow(int minCapacity) {
                int oldCapacity = elementData.length;
                if (oldCapacity > 0 || elementData != DEFAULTCAPACITY_EMPTY_ELEMENTDATA) {
                    int newCapacity = ArraysSupport.newLength(oldCapacity,
                            minCapacity - oldCapacity, // minimum growth
                            oldCapacity >> 1);         // preferred growth
                    return elementData = Arrays.copyOf(elementData, newCapacity);
                } else {
                    return elementData = new Object[Math.max(DEFAULT_CAPACITY, minCapacity)];
                }
            }
 */
public class ArrayListTest01 {
    public static void main(String[] args) {

        // 创建 ArrayList 集合

        ArrayList<String> list1 = new ArrayList<>();

        ArrayList<String> list2 = new ArrayList<>(20);

        Collection<String> names = new HashSet<>();
        names.add("a");
        names.add("b");
        names.add("c");
        ArrayList<String> list3 = new ArrayList<>(names);

        // 获取 ArrayList 集合对象还有其他的方法，例如 Arrays 工具类中提供了一个静态方法，可以获取一个 ArrayList 集合。
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);
        System.out.println(list);

        String[] strs = {"孙悟空", "猪八戒", "沙僧", "唐僧"};
        List<String> persons = Arrays.asList(strs);
        System.out.println(persons);

        // 重点：通过 Arrays 工具类中的 asList 方法返回的 List 集合，不能够进行增删元素，可以修改元素。
        list.set(1, 200);
        System.out.println(list);
//        list.remove(1);  // java.lang.UnsupportedOperationException
        System.out.println(list);
    }
}
