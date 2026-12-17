package com.harry.Test01;

/*
    当前程序不使用枚举类型，分析程序存在哪些问题，设计上的缺陷？

        至少可以发现两个缺陷：
            第一：可读性差
            第二：不安全

        枚举类型出现：
            第一：增强可读性
            第二：类型安全，尽量在编译阶段检查出问题
                 尽可能所有的错误在编译阶段发现出来

*/
public class EnumTest {
    public static void main(String[] args) {
        // 调用print方法

        // 如果是枚举类就可以把错误的发现提前至编译时
        print(Season.SPRING);
        print(Season.SUMMER);
        print(Season.AUTUMN);
        print(Season.WINTER);
        // 其实这里如果是 5 的话就已经不对了 -> 但是编译器没有发现，认为是合法的

        // 这里的遍历
        for (Season s : Season.values()) {
            System.out.println(s);
        }

        // 获取0到3之间的随机数
        int num = new java.util.Random().nextInt(4);

        System.out.println(num);
        // 根据随机数，得到枚举值
        Season season = Season.values()[num];

        // 判断season的取值，从而输出对应季节的特点
        switch(season) {
            // 在switch中Season.SPRING可以简写为SPRING
            case SPRING:
                System.out.println("春意盎然");
                break;
            case SUMMER:
                System.out.println("夏日炎炎");
                break;
            case AUTUMN:
                System.out.println("秋高气爽");
                break;
            case WINTER:
                System.out.println("冬雪皑皑");
                break;
        }
    }

    public static void print(Season season) {
        if (season == Season.SPRING) {
            System.out.println("春季");
        } else if (season == Season.SUMMER) {
            System.out.println("夏季");
        } else if (season == Season.AUTUMN) {
            System.out.println("秋季");
        } else if (season == Season.WINTER) {
            System.out.println("冬季");
        }
    }
}
