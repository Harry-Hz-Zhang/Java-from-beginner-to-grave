package com.harry;

/*
    关于Java类库中提供的一个可变长度的字符串：「为什么用？」为了提高效率，提升空间复杂度

        1. java中提供了可变长度的字符串类型，包括两个：
            java.lang.StringBuilder
            java.lang.StringBuffer

        2. 两个可变长的字符串的区别：
            StringBuilder 是非线程安全的。
            StringBuffer 是线程安全的。所有方法带 synchronized -> 效率低

            StringBuilder 和 StringBuffer 就是为了字符串的拼接所准备的。
            最多也就是扩容一下数组，空间
            在实际的开发中一定不要使用 String 和 + 的组合

        3. 实际开发中使用 StringBuilder 最多：
            绝大多数场景都是单线程拼接字符串，StringBuilder 没有加锁，效率更高；
            只有在多个线程共享同一个可变字符串时，才需要用到 StringBuffer。

        4. 关于这两个东西的原理是什么？
            StringBuffer 和 StringBuilder 是抽象类 AbstractStringBuilder 的子类
            这个抽象类中有一个属性「byte[] value」
            这个 value 中没有前缀 final 的修饰

        5. 优化 StringBuffer 以及 StringBuilder 的方式就是初始化的时候多初始化一些容量
            减少底层的扩容次数，提升效率
            扩容的方式是 （原容量 + 1） * 2

*/
public class StringBufferTest01 {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer(123);
        StringBuffer sb1 = new StringBuffer();

        // 这里的 append 方法是支持重载的所以多种类型都可以，支持拼接
        sb1.append("1234");
        sb1.append("1234");
        sb1.append("124" + ",");
        sb1.append(true);
        sb1.append(1.123123);

        // StringBuffer 和 StringBuilder 会自动扩容
        System.out.println(sb1);
        /*
            关于链式调用
         */
        sb.append("1").append("2").append("3");
        User u = new User();
        u.m1().m2().m1();
    }
}

class User {
    public User m1() {
        return this;
    }
    public User m2() {
        return this;
    }
}