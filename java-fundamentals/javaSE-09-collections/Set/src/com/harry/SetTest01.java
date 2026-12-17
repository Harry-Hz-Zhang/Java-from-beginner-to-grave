package com.harry;

import java.util.HashSet;
import java.util.Set;

/*
    1. 特点：无序不可重复
    2. 要求存进来的元素同时重写：hashCode + equals 「自定义类型的时候」
 */

public class SetTest01 {
    public static void main(String[] args) {
        Set<String> s = new HashSet<>();
        s.add("1");
        s.add("2");
        s.add("3");
        s.add("4");
        s.add("5");
        s.add("5");
        s.add("5");
        for (var e : s) {
            System.out.println(e);
        }
    }
}
