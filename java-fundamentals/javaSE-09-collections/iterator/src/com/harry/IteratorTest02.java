package com.harry;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 *  for-each 和 Iterator 的区别：
 *      1. 使用for-each不但能遍历集合，还能遍历数组，但是使用Iterator只能遍历集合。
 *      2. 使用for-each遍历集合时不能删除元素，但是使用Iterator遍历集合时可以删除元素。
 */

public class IteratorTest02 {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        // for-each可以遍历数组
        for (int num : arr) {
            System.out.println(num);
        }

        // for-each也可以遍历集合
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        for (String s : list) {
            System.out.println(s);
        }

        // 但是 迭代器 iterator 无法遍历数组，只能遍历集合
        for (var it = list.iterator(); it.hasNext(); ) {
            System.out.println(it.next());
        }

        // 使用for-each遍历集合时不能删除元素
        // 不能删除元素的原因是：
        // 第一： 没有迭代器对象，无法调用 it.remove()
        // 第二： 如果for-each过程中调用了 list.remove() 会抛并发修改异常。
        for(String s : list){
            System.out.println(s);
        }
    }
}
