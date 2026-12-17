package com.harry.integer;

import java.util.Scanner;

public class IntegerTest02 {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);

        Scanner in = new Scanner(System.in);
        long x = in.nextLong();
        if (x < Integer.MIN_VALUE) {
            System.out.println("true!");
        }

        Integer a = 123;
        Integer b = 123;
        Integer a_ = new Integer(123);
        Integer b_ = new Integer(123);

        System.out.println("++++++++++++++++++++");
        System.out.println(a == b);  // true
        System.out.println(a_ == b_);
        System.out.println(a_ == b);
        System.out.println(a == b_);
        System.out.println(a.equals(b));
        System.out.println(a_.equals(b_));
        System.out.println("++++++++++++++++++++");

        int res = Integer.compare(200, 1);
        int z = Integer.max(1000, 101023);
        int z_ = IntegerTest02.compare(1000, 123123);

        res = Integer.parseInt("123");
        System.out.println(res + 1 );
        Integer i1 = 123;

        int i = a.intValue();
    }

    private static int compare(int a, int b) {
        return a >= b ? 1 : (a == b ? 0 : -1);
    }
}
