package com.harry;

import java.util.*;

/*
    1. Collection和Collections有什么区别?
        Collection是集合框架的顶级接口。
        Collections是工具类。

    2. Collections工具类中的构造方法私有化的，所有方法都是static修饰的。

    3. 重点掌握集合工具类当中的以下方法:
        排序（sort）  这里的 api 中只是提供了对于集合的排序，所应该把别的集合都封装成为 List 然后排序
        混排（shuffle）
        反转（reverse）
        替换所有的元素（fill）
 */

public class CollectionsTest01 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(10);
        list.add(9);

        // 对List集合中的元素排序。
        Collections.sort(list);
        System.out.println(list);

        List<Student> linkedlist = new LinkedList<>(List.of(new Student[]{
                new Student("alice", 10),
                new Student("bob", 12),
                new Student("cali", 61),
                new Student("david", 22),
                new Student("alice", 20),
        }));
        linkedlist.addFirst(new Student("bob", 31));
        System.out.println(linkedlist);
        Collections.sort(linkedlist);
        System.out.println(linkedlist);
        Collections.sort(linkedlist, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return o1.name.compareTo(o2.name);
            }
        });
        System.out.println(linkedlist);

        // 对Set怎么排序?
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(10);
        set.add(7);

        // 把Set转换成List集合
        List<Integer> myList = new ArrayList<>(set);
        Collections.sort(myList);
        System.out.println(myList);
    }
}
