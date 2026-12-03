package com.harry.fundamentals.ch01.packagedemo;

import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("请输入一个整数：");
            int number = input.nextInt();
            System.out.println("你输入的是 " + number);
        }
    }
}
