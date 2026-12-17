package com.harry.define.Class;

/*
    在 class 上定义泛型
    这里的 AAA BBB CCC 都是形参
    类型定义的泛型可以通过「,」的方式隔开
 */

public class MyClass<AAA, BBB, CCC> {
    public void m1(AAA a, BBB b, CCC c) {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }

    public AAA m2(AAA a, BBB b, CCC c) {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        return a;
    }
}
