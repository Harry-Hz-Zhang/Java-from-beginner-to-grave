package com.harry;

/*
    画出内存图：
        1. 字符串的使用非常频繁，java中为了提高字符串的访问效率，给字符串专门准备了一个字符串常量池。
        2. 为什么有了字符串常量池效率就高了呢？
            省去了创建字符串对象的过程，提高了效率。
            主要还是因为在类加载阶段，就将当前类中所有双引号括起来的字符串字面量全部创建，并将其存放到"字符串常量池"中。
        3. 字符串常量池在JDK8及之后，存储在堆内存当中。
        4. 字符串常量池本身是不存储字符串对象的，存储的是字符串对象的内存地址。（字符串常量池在底层是一个哈希表的结构）
        5. String类本身是不能被继承的。因为它是final修饰的。
        6. 字符串字面量本身是不可变的。这句话怎么理解呢？
            "abc" 只要类加载的时候，创建好，并存储到字符串常量池中。这一辈子就不能变了。
            "abc" 不可能变成 "abcd"

 */
public class StringTest01 {
    public static void main(String[] args) {
        // 创建字符串的第一种方式，直接采用字面量的方式。
        String s1 = "hello";
        // s1 是可变的， 因为这是一个变量
        s1 = "helloabc";
        s1 = "hello";

        final String s2 = "hello";
        //        s2 = "h";
        //        因为 final 修饰所以不可变
        //        s2 本身作为一个不可变指针只指向 "hello" 这个 String 对象

        /*
        public final class String implements java.io.Serializable, Comparable<String>, CharSequence,
                       Constable, ConstantDesc {
        @Stable
        private final byte[] value;
         */
        String s1_ = "hello";
        System.out.println(s1_ == s1);

        s1_ = new String("hello");
    }
}
