package com.harry;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/*
    关于 java.util.Collection 接口中的公共常用方法：
        int size();	获得集合中存储元素的个数
        boolean isEmpty();	判断集合是否为空
        boolean add(E e);	在集合末尾添加元素
        boolean addAll(Collection<? extends E> c);	将集合c中所有元素增加到当前集合的末尾

        boolean remove(Object o);	删除集合中的某个元素
        boolean removeAll(Collection<?> c);	移除两个集合都包含的元素（移除交集元素）

        boolean retainAll(Collection<?> c);	保留两个集合都包含的元素（保留交集元素）
        boolean contains(Object o);	判断集合中是否包含某个元素
        boolean containsAll(Collection<?> c);	判断当前集合中是否包含c集合中的所有元素

        Object[] toArray();	把集合中元素转化成Object数组

        void clear();	清除集合中的存储的所有元素

        Iterator<E> iterator();	获得集合的迭代器（用于遍历集合）
*/
public class CollectionTest01 {
    public static void main(String[] args) {
        // 创建集合对象
        Collection<String> c = new ArrayList<>();
        c.add("harry");
        c.add("zhz");
        c.add("Hz");

        Collection<String> names = new ArrayList<>();
        names.add("张宏泽");
        names.add("Hz-186");

        c.addAll(names);

        System.out.println("元素个数「c.size()」：" + c.size());
        System.out.println(c.isEmpty()); // false
        c.clear();
        System.out.println("clear() 之后 元素个数「c.size()」：" + c.size());
        System.out.println(c.isEmpty()); // true

        Object[] objs = c.toArray();
        System.out.println(Arrays.toString(objs));

        {
            c.add("harry");
            c.add("zhz");
            c.add("Hz");
            System.out.println("集合 c 中是否包含 harry:" + c.contains("harry"));
            System.out.println("集合 c 中是否包含 hz:" + c.contains("hz"));

            // 这里的 contains 是使用 equls 来比较的

            System.out.println(c.size());

            c.add(new String("harry"));
            c.add(new String("harry"));
            c.add(new String("harry"));

            c.remove("harry");
            System.out.println(c.size());
            System.out.println("集合 c 中是否包含 harry:" + c.contains("harry"));

            System.out.println(Arrays.toString(c.toArray()));
        }
    }
}
