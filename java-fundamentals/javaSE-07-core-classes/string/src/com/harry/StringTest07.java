package com.harry;

public class StringTest07 {
    public static void main(String[] args) {
        // 输出结果是什么？还是出现空指针异常？
        String s1 = null;
        System.out.println(s1); // null

        String s2 = s1 + null;
        System.out.println(s2); // nullnull

        // 创建了几个对象（1个）
        String s = "a" + "b";

        // 创建了几个对象（5个）
        // "a"、"b"、new String("b")导致堆中1个、s1+s2 拼接的时候底层有一个StringBuilder对象、拼接之后生成一个新String对象。
        String s4 = "a";
        String s5 = new String("b");
        String s3 = s4 + s5;
    }
}

// Util
final class StringMethod {
    // 获取指定字符串中大写字母、小写字母、数字的个数
    public static int[] getNum(String s) {
        int upper = 0, lower = 0, digit = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') upper++;
            else if (c >= 'a' && c <= 'z') lower++;
            else if (c >= '0' && c <= '9') digit++;
        }
        return new int[]{upper, lower, digit};   // [大写, 小写, 数字]
    }

    public static int count(String s, char c) {
        int ans = 0, l = 0, res = 0;
        while ((res = s.indexOf(c, l)) != -1) {
            l = res + 1;
            ans ++;
        }
        return ans;
    }

    public static String trimSpace(String s) {
        int l = 0, r = s.length() - 1;
        while (l <= r && s.charAt(l) == ' ') l++;
        while (l <= r && s.charAt(r) == ' ') r--;
        return s.substring(l, r + 1);
    }
}
