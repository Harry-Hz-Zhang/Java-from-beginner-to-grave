package com.harry.integer;

/*
    1. 以 java.lang.Integer类为样例
    2. 什么是装箱？什么是拆箱？
        装箱（boxing）：基本类型 ==> 包装类型 （int ==> Integer）
        拆箱（unboxing）：包装类型 ==> 基本类型 （Integer ==> int）
    3. 怎么装箱？
        3.1 调用构造方法。
    4. 怎么拆箱？
 */

public class IntegerTest01 {
    public static void main(String[] args) {
        // 下面这个方法已经过时了：
        Integer i = new Integer(1);
        Integer x = new Integer("123649");

        // 更加新的写法是：
        Integer z = Integer.valueOf("1231");
        Integer z_ = 1976;

        System.out.println(x);

        try {
            Integer y = new Integer("x");
            // 必须是数字！
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        int v = x.intValue();
        int vv = i;  // 所以这个写法更简洁


    }
}
