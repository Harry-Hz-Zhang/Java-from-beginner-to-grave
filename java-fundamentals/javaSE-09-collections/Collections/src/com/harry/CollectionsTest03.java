package com.harry;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsTest03 {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            a.add(i);
        }
        for (int i = 0; i < a.size(); i++) {
            System.out.print(a.get(i) + (i == a.size() - 1 ? "\n" : " "));
        }
        Collections.reverse(a);
        System.out.println(a);

        // 实例化一个list集合
        ArrayList<Integer> list = new ArrayList<>();
        // 添加元素
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        // 填充元素
        Collections.fill(list, 666);;
        // 遍历集合
        System.out.println(list);
    }
}
