package com.harry;

import java.util.ArrayList;
import java.util.List;

/**
 *  List 集合专属的迭代器
 *      使用ListIterator迭代器，不但能“从前往后”遍历集合，
 *      还可以“从后往前”遍历集合，并且遍历集合的过程中还能删除、修改和插入元素
 *
 *  List 的特点就是：有序可重复
 */
public class ListIteratorTest01 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(new Integer[]{1, 2, 3, 4, 5, 6}));
        // 获取 ListIterator
        /*
          ListIterator<E> listIterator();	获得迭代器
          ListIterator<E> listIterator(int index);	获得迭代器，游标位置指定为：index
         */

        var it_first = list.listIterator();
        while (it_first.hasNext()) {
            System.out.println(it_first.next());
        }

        var it_last = list.listIterator(list.size());
        while (it_last.hasPrevious()) {
            System.out.println(it_last.previous());
        }

        /*
            void remove();	删除当前迭代器遍历出来的元素
            void set(E e);	修改当前迭代器遍历出来的元素
            void add(E e);	在遍历出来元素“之前”或“之后”插入元素
         */
        // 1. remove()：删除当前遍历出来的元素
        var itRemove = list.listIterator();
        while (itRemove.hasNext()) {
            Integer num = itRemove.next();
            if (num.equals(3)) {
                itRemove.remove();
            }
        }
        System.out.println("remove后：" + list);

        // 2. set(E e)：修改当前遍历出来的元素
        var itSet = list.listIterator();
        while (itSet.hasNext()) {
            Integer num = itSet.next();
            if (num == 2) {
                itSet.set(20);
            }
        }
        System.out.println("set后：" + list);

        // 3. add(E e)：在游标当前位置插入元素（从前往后遍历时，插入到刚遍历元素之后）
        var itAdd = list.listIterator();
        while (itAdd.hasNext()) {
            Integer num = itAdd.next();
            if (num == 4) {
                itAdd.add(40);
            }
        }
        System.out.println("add后：" + list);
    }
}

/*
  Iterator和ListIterator的区别：
  1. Iterator应用于Set集合和List集合，但是ListIterator只能应用于List集合。
  2. Iterator只能从前往后遍历集合，而ListIterator能从前往后和从后往前遍历集合。
  3. Iterator只有remove()方法，而ListIterator有remove()、add()和set()方法。
 */
