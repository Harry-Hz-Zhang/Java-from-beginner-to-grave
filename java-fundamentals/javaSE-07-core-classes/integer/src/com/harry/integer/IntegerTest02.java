package com.harry.integer;

public class IntegerTest02 {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);

        int res = Integer.compare(200, 1);
        int z = Integer.max(1000, 101023);
        int z_ = IntegerTest02.compare(1000, 123123);

        res = Integer.parseInt("123");
        System.out.println(res + 1 );
        Integer i1 = 123;
    }

    private static int compare(int a, int b) {
        return a >= b ? 1 : (a == b ? 0 : -1);
    }
}
