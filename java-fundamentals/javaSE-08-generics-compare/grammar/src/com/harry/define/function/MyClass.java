package com.harry.define.function;

/*
    在方法上定义泛型
 */
public class MyClass {

    // 静态方法
    // 在方法上定义泛型，需要写在返回值类型的前面
    public static <T> T m1(T obj) {
        return obj;
    }

    // 实例方法
    public <T, E> T m2(T a, E b) {
        return a;
    }
}
