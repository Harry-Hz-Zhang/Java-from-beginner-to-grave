package com.harry;

public class BooleanTest01 {
    public static void main(String[] args) {
        Boolean b1 = Boolean.valueOf("true");
        boolean b = b1.booleanValue();

        var b2 = Boolean.parseBoolean("true");
    }
}
