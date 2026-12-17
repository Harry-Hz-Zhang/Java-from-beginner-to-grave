package com.harry.define.function;

public class MyClassTest {
    public static void main(String[] args) {
        // 调用静态方法
        String s = MyClass.m1("abc");

        // 调用实例方法
        MyClass myClass = new MyClass();
        String s2 = myClass.m2("abc", 123);

        System.out.println(s + "\n" + s2);
    }
}
