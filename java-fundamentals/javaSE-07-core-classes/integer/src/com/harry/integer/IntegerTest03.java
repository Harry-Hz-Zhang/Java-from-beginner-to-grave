package com.harry.integer;

/*
    三种类型的互相转换：
        int、Integer、String
 */
public class IntegerTest03 {
    public static void main(String[] args) {
        // int --> Integer
        int num = 100;
        Integer i = Integer.valueOf(num);

        // Integer --> int
        int myNum = i.intValue();

        // int --> String
        String s = String.valueOf(100);

        // String --> int
        int i1 = Integer.parseInt(s);

        // String --> Integer
        Integer i2 = Integer.valueOf(s);

        // Integer --> String
        String s1 = String.valueOf(i2);
    }
}
