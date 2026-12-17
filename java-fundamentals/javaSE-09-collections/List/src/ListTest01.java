import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/**
 * 1. List 集合的特点：有序可重复
 *      List 是一个有序的、可以重复、可以存储 null 的集合。
 *      - 有序：List 中每个元素都有下标（有序体现在有下标），可以根据下标访问元素，存入和取出的顺序一致。
 *      - 可重复：List 中允许加入重复的元素。例如加入一个 1，还能再加一个 1。
 *
 * 2. List 接口常用方法
 *      void add(int index, E element);                         在 index 索引位置插入元素
 *      boolean addAll(int index, Collection<? extends E> c);   在 index 索引位置插入 c 集合中的所有元素
 *      E set(int index, E element);                            修改索引为 index 对应的元素
 *      E get(int index);                                       获得索引为 index 对应的元素（List 集合特有的遍历方式）
 *      E remove(int index);                                    删除索引为 index 对应的元素
 *      int indexOf(Object o);                                  从前往后查询指定元素的索引，不存在返回 -1
 *      int lastIndexOf(Object o);                              从后往前查询指定元素的索引，不存在返回 -1
 *      List<E> subList(int fromIndex, int toIndex);            获得指定索引范围的集合元素
 *      ListIterator<E> listIterator();                         获得 List 接口对应的迭代器
 */

public class ListTest01 {
    public static void main(String[] args) {
        // 创建 List 集合对象
        List<Integer> a = new ArrayList<>(List.of(new Integer[]{11, 22, 33}));
        System.out.println("初始集合 a：" + a);

        // 1. void add(int index, E element)：在指定索引位置插入元素，原位置及后续元素整体后移
        a.add(1, 15);
        System.out.println("a.add(1, 15) 之后：" + a);

        // 2. E set(int index, E element)：修改指定索引对应的元素，并返回修改前的旧元素
        Integer oldValue = a.set(2, 222);
        System.out.println("a.set(2, 222) 被替换的旧元素：" + oldValue);
        System.out.println("修改后的集合 a：" + a);

        // 3. boolean addAll(int index, Collection<? extends E> c)：在指定索引位置插入集合 c 中的所有元素
        Collection<Integer> names = new ArrayList<>(List.of(new Integer[]{1, 2, 3, 2}));
        a.addAll(1, names);
        System.out.println("a.addAll(1, names) 之后：" + a);

        // 4. E get(int index)：获得指定索引对应的元素（List 特有，也可配合下标遍历）
        var e = a.get(1);
        System.out.println("a.get(1) 获取的元素：" + e);

        // 5. E remove(int index)：删除指定索引对应的元素，并返回被删除的元素
        // 注意：当集合元素类型为 Integer 时，传入 int 会优先匹配 remove(int index) 按下标删除，而非按元素值删除
        Integer removed = a.remove(1);
        System.out.println("a.remove(1) 删除的元素：" + removed);
        System.out.println("删除后的集合 a：" + a);

        // 6. int indexOf(Object o)：从前往后查询指定元素第一次出现的索引，不存在返回 -1（底层使用 equals 比较）
        System.out.println("元素 2 首次出现的索引 a.indexOf(2)：" + a.indexOf(2));
        System.out.println("元素 999 首次出现的索引 a.indexOf(999)：" + a.indexOf(999));

        // 7. int lastIndexOf(Object o)：从后往前查询指定元素第一次出现的索引，不存在返回 -1
        System.out.println("元素 2 最后一次出现的索引 a.lastIndexOf(2)：" + a.lastIndexOf(2));
        System.out.println("元素 999 最后一次出现的索引 a.lastIndexOf(999)：" + a.lastIndexOf(999));

        // 8. List<E> subList(int fromIndex, int toIndex)：获得指定索引范围的集合元素（左闭右开 [fromIndex, toIndex)）
        // 注意：subList 返回的是原集合的视图，对子集合的修改会直接影响原集合
        List<Integer> sub = a.subList(1, 4);
        System.out.println("a.subList(1, 4) 子集合：" + sub);

        // 9. ListIterator<E> listIterator()：获得 List 接口专属迭代器（支持正向/反向遍历，以及在遍历中增改元素）
        ListIterator<Integer> it = a.listIterator();
        System.out.print("ListIterator 正向遍历：");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // 正向遍历结束后游标位于集合末尾，可直接利用 hasPrevious() 与 previous() 进行反向遍历
        System.out.print("ListIterator 反向遍历：");
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
        System.out.println();
    }
}
