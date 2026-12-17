package com.harry.bignumber;

import java.math.BigDecimal;

/*
    如果觉得double精度较低，尤其在财务系统当中，要求高精度，非常适合使用：java.math.BigDecimal
 */
public class BigDecimalTest {
    public static void main(String[] args) {
        BigDecimal num1 = new BigDecimal("3.14");
        BigDecimal num2 = new BigDecimal("3.5");

        System.out.println(num1.add(num2));
        System.out.println(num1.subtract(num2));
        System.out.println(num1.multiply(num2));
        System.out.println(num1.divide(num2));
    }
}
