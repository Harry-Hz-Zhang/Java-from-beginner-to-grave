package acm.harry.SequentialStructure;

import java.util.Scanner;

public class T1023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 先将整数转换为标准字符串
        String s = String.valueOf(n);
        // 利用可变字符串构建器类完成反转，并重新转为不可变字符串
        String reversed = new StringBuilder(s).reverse().toString();

        System.out.println(reversed);
    }
}
