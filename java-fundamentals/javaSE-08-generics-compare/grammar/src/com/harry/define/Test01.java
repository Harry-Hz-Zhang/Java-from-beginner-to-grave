package com.harry.define;

import java.util.ArrayList;

/**
 * 泛型通配符:
 *  1. 无限定通配符，<?>，此处“？”可以为任意引用数据类型。
 *  2. 上限通配符，<? extends Number>，此处“？”必须为Number及其子类。
 *  3. 下限通配符，<? super Number>，此处“？”必须为Number及其父类。
 */

public class Test01 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("abc");
        list1.add("def");
        print(list1);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        print(list2);

        test01(new ArrayList<C>());
        test01(new ArrayList<B>());
//        test01(new ArrayList<A>());
    }

    // 注意:jdk中如果一个类是支持泛型的，但是你用的时候没有指定泛型信息，那么编译器会报警告。
    //public static void print(ArrayList list){

    // 怎么消除警告？使用泛型。
    // 以下这个代码它不是定义泛型，是使用泛型。? 是泛型实参。
    public static void print(ArrayList<?> list) {
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            System.out.println(obj);
        }
    }

    public static void test01(ArrayList<? extends B> list) {

    }
    public static void test02(ArrayList<? super B> list) {

    }

    class A {}
    class B extends A {}
    class C extends B {}
}

