package com.harry.doublee;

public class DoubleTest01 {
    public static void main(String[] args) {
        Double x = Double.valueOf("1.231");

        double dou = x.doubleValue();
        double t1 = x;

        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.toString(x));
    }
}
