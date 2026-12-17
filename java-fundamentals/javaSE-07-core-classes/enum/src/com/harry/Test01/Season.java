package com.harry.Test01;

/*
    可读性 + 安全
 */

public enum Season {
    // 下面是 4个 枚举值
    // 每一个值都是 Season 类型的对象
    // 所以下面都是对象
    SPRING, SUMMER, AUTUMN, WINTER
}

/*  本质上也是一个 class
    不能被继承 -> final
    枚举是 Object 的子类
    里面全部都是 静态的方法 + 变量

    public final class Season extends java.lang.Enum {
        public static final Season SPRING;
        public static final Season SUMMER;
        public static final Season AUTUMN;
        public static final Season WINTER;
        public static Season[] values();
        public static Season valueOf(String str);
        static {}
    }
 */
