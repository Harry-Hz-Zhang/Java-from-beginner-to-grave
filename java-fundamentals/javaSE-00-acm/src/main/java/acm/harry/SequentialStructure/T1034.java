package acm.harry.SequentialStructure;

import java.util.Scanner;

public class T1034 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        double ans = a * 0.2 + b * 0.3 + c * 0.5;

        System.out.println((int)ans);
    }
}
