package com.harry.packagedemo.service;

/**
 * 知识点 5：利用 package 机制实现命名空间隔离，避免类名冲突。
 *
 * JDK 标准库中已经存在 java.util.Date 和 java.sql.Date。
 * 借助 package 命名空间，我们可以在自己的包 com.harry.packagedemo.service 中
 * 同样定义一个名为 Date 的业务类，而不会与标准库冲突。
 */
public class Date {

    private final int year;
    private final int month;
    private final int day;

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public String format() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}
