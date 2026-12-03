package acm.harry.SequentialStructure;

import java.util.Scanner;

public class T1047 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        long a = input.nextLong();
        long b = input.nextLong();

        System.out.println(a * b - a - b);
    }
}
