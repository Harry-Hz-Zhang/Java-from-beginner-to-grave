package com.harry.define.Interface;

/*
    在 class 上定义泛型
    这里的 AAA BBB CCC 都是形参
    类型定义的泛型可以通过「,」的方式隔开
 */

public class MyClass<AAA, BBB, CCC, E> implements MyInterface<E> {  // 如果本身还需要别的类型
    public AAA m2(AAA a, BBB b, CCC c) {
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        return a;
    }
    @Override
    public void m1(E e) {
        System.out.println(e);
    }
}

class IntegerImpl<E> implements MyInterface<E> {  // 没有确定
    @Override
    public void m1(E e) {
        System.out.println(e);
    }
}

class IntegerImpl1 implements MyInterface<String> {  // 已经确定了这个泛型的 class
    @Override
    public void m1(String e) {
        System.out.println(e);
    }
}