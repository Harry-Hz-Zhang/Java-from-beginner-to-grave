package com.harry.define.Class;

/*
    在这里使用「类上定义」的泛型
    重点：在class 上定义的泛型，必须通过构造方法来使用

    同时因为静态方法就是和 class 有关系的，所以不能使用泛型的相关的内容

    泛型 -> 「实例化对象」
 */
public class MyClassTest {
    public static void main(String[] args) {
        MyClass<String, Integer, Boolean> myClass = new MyClass<>();
        myClass.m1("harry", 1, false);

        MyClass<Double, Integer, Boolean> myClass2 = new MyClass<>();
        Double res =myClass2.m2(4.12, 1, false);
        System.out.println(res);
    }
}
