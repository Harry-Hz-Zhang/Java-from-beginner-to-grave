package com.harry;

import java.util.ArrayList;
import java.util.SequencedCollection;

/**
 * 1. SequencedCollection 是JDK21引入的新接口。
 * 2. 表示有序的集合。
 * 3. 什么是有序？
 *      存进去的顺序和取出的顺序一致，叫做有序。
 *      能够按照元素大小顺序自动排序，也叫有序。
 * 4. SequencedCollection 基于Collection扩展了一些方法，这些方法是“有序的集合” 特有的。
 *
 * 关于 java.util.SequencedCollection 接口中的公共常用方法
 *      void addFirst(Object o)：向头部添加
 *      void addLast(Object o)：向末尾添加
 *      Object removeFirst()：删除头部
 *      Object removeLast()：删除末尾
 *      Object getFirst()：获取头部节点
 *      Object getLast()：获取末尾节点
 *      SequencedCollection reversed(); 反转集合中的元素
 */

public class SequencedCollectionTest01 {
    public static void main(String[] args) {
        SequencedCollection<Integer> a = new ArrayList<>();

        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        System.out.println(a);

        a.addFirst(0);
        a.addLast(5);
        System.out.println(a);

        a.removeFirst();
        a.removeLast();
        System.out.println(a);

        var b = a.reversed();
        System.out.println(b);
    }
}
