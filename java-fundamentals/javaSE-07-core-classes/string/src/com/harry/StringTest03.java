package com.harry;

// 常见的查找类方法
public class StringTest03 {
    public static void main(String[] args) {
        // 字符串的长度
        System.out.println("abcdef".length());

        // 获取对应位置的 charAt
        System.out.println("jack".charAt(0)); // 可能越界

        // indexOf("XXX"): "XXX" 子串第一次出现的位置
        System.out.println("asdfkbuiadbfbadfh".indexOf("x"));  // -1
        System.out.println("asdfkbuiadbfbadfh".indexOf("h"));  // 16

        // indexOf(String sub, int index): 从指定的位置开始获取第一个子串出现的位置
        System.out.println("asdfkbuiadbfbadfh".indexOf("a", 1));  // 8

        // contains(String)
        System.out.println("asdfkbuiadbfbadfh".contains("a")); // true
        System.out.println("asdfkbuiadbfbadfh".indexOf("aadsf", 1) >= 0 ? "true" : 0);  // 8

        // lastIndexOf(String sub, int index);
        System.out.println("asdfkbuiadbfbadfh".lastIndexOf("a", 13));  // 13
        System.out.println("asdfkbuiadbfbadfh".lastIndexOf("a", 12));  //  8

        System.out.println("asdfkbuiadbfbadfh".startsWith("a"));

        String url = "http://www.harry.com";
        // 判断url是否采用的http:协议,就是判断字符串是否以"http:"开头
        boolean flag = url.startsWith("http:");
        System.out.println("flag:" + flag); // 输出：true

        // 判断网站域名是否是.cn域名，也就是判断字符串是否以.cn结尾
        boolean flag_1 = url.endsWith(".cn");
        System.out.println("flag_1:" + flag_1); // 输出：false


    }
}
