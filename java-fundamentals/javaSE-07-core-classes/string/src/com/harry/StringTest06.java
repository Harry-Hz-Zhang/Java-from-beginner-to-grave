package com.harry;

/*
    String 的新增方法：
        intern();
        strip() 去除前后空白;
        join;
 */
public class StringTest06 {
    public static void main(String[] args) {
        String s1 = new String(new byte[]{97, 98, 99});
        String s2 = s1.intern();
        String s3 = "abc";
        System.out.println(s1 == s2 && s2 == s3);

        // trim() 去除前后空白，但是去除不了中文的前后空白
        // 加强版就是 strip();

        String s = "    " + "h" + "    ";
        String str0 = s.strip();
        System.out.println("->" + str0 + "<-");
        String str1 = s.stripLeading();
        String str2 = s.stripTrailing();
        System.out.println("->" + str1 + "<-" + '\n' + "->" + str2 + "<-");

        String[] ss = {"1", "2", "3"};
        String ans = String.join("-", ss);

        System.out.println(ans);
        System.out.println(String.join("-", ans));
    }
}
