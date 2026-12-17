package com.harry.bignumber;

import java.math.BigInteger;

public class BigIntegerTest {
    public static void main(String[] args) {
        // 创建一个BigInteger
        BigInteger num1 = new BigInteger("99999999999999999999999999999999999999999999999999999999999999999999999");
        BigInteger num2 = new BigInteger("11111111111111111111111111111111111111111111111111111111111111111111111");

        // 求和
        //num1 + num2; // 错误的。
        BigInteger num3 = num1.add(num2);
        System.out.println(num3);

        BigInteger num4 = num1.subtract(num2);
        System.out.println(num4);

        BigInteger num5 = num1.multiply(num2);
        System.out.println(num5);

        BigInteger num6 = num1.divide(num2);
        System.out.println(num6);
    }
}
