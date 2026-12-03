package acm.harry.SelectionStructures;

import java.util.Scanner;

public class K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = 0, n = 0;

        for (int i = 1; i <= 10; i++) {
            int x = sc.nextInt();
            switch (Integer.signum(x)) {
                case 1 -> p++;
                case -1 -> n++;
            }
        }
        System.out.println("positive:" + p + "\nnegative:" + n);
    }
}
