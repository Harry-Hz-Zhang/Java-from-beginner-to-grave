package acm.harry.LoopStructures;

import java.util.Scanner;

public class T1001 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (input.hasNextInt()) {
            int n = input.nextInt();

            for (int i = 1; i <= n; i++) {
                int m = i * 2 - 1;
                for (int j = 1; j <= n - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= m; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }

            for (int i = n - 1; i >= 1; i--) {
                int m = i * 2 - 1;
                for (int j = 1; j <= n - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 1; j <= m; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
