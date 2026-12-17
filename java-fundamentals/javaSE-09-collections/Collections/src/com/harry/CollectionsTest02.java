package com.harry;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsTest02 {
    public static void main(String[] args) {
        // 实例化一个list集合
        ArrayList<Integer> list = new ArrayList<>();
        // 添加元素
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        // 随机排序
        Collections.shuffle(list);
        // 遍历集合
        for (Integer integer : list) {
            System.out.println(integer);
        }
    }
}
