package com.harry.Test02;

public class SeasonTest {
    public static void main(String[] args) {
        System.out.println(Season.AUTUMN.getDesc());
        System.out.println(Season.AUTUMN.getName());

        print(Season.SUMMER);
    }

    public static void print(Season s) {
        switch (s) {
            case SPRING -> System.out.println(s);
            case SUMMER -> System.out.println(s);
            default -> System.out.println(s);
        }
    }
}