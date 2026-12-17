package com.harry.integer;

/*
    JDK5的新特性：自动装箱和自动拆箱
        1. 引入这种机制的目的就是方便程序员的编程。
        2. 自动装箱？
            auto-boxing
            Integer x = 1000; 这个代码底层实际上执行的是什么？Integer x = new Integer(1000);
        3. 自动拆箱？
            auto-unboxing
            int y = x;  这个代码底层实际上执行的是什么？int y = x.intValue();
 */
public class IntegerTest04 {
    public static void main(String[] args) {
        // 手动装箱
        Integer x = new Integer(1000);
        // 手动拆箱
        int y = x.intValue();
        // 自动装箱
        Integer k = 1000;
        // 自动拆箱
        int f = k;
        m(100);

        Integer mm = null;
        try {
            System.out.println(mm + 1); // 这里会引发空指针的异常
            // 是因为底层其实是自动拆箱 mm.intValue() + 1;
        } catch (Exception e) {
            e.printStackTrace();
        }

        Integer a = 1000; // Integer a = new Integer(1000);
        Integer b = 1000; // Integer b = new Integer(1000);
        System.out.println(a == b); // false
        Integer c = 127;
        Integer d = 127;
        System.out.println(c == d); // true


    }

    public static void m(Object obj) {
        // 这里产生了一个自动的装箱 Object obj = new Integer(100);
        System.out.println(obj);
    }
}
