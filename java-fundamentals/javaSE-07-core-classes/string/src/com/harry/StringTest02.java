package com.harry;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public class StringTest02 {
    public static void main(String[] args) {
        String x = "xyz";
        String y = "x" + "yz";
        System.out.println(x == y);  // true

        // 1.创建一个空字符串
        String str1 = new String(); // 存储内容：""
        // 2.通过常量字符串来创建字符串
        String str2 = new String("jkweilai"); // 存储内容："jkweilai"

        // 解码编码的默认方式
        System.out.println(Charset.defaultCharset());

        // 3.通过byte数组来创建字符串
        byte[] bytes1 = new byte[] {65, 66, 67, 68, 69};
        // 3.1把byte数组全部元素作为字符串的内容来创建字符串
        String str3 = new String(bytes1); // 存储内容："ABCDE"
        // 解码 decode 默认 UTF-8
        // 3.2选择一部分元素
        String str4 = new String(bytes1, 1, 2);
        System.out.println(str3 + "\n" + str4);

        // 给定一个字符串转化成 byte 数组 -> encodes 也就是编码的过程
        String str5 = "harry";
        byte[] bytes2 = str5.getBytes();  // 编码 encode 默认 UTF-8
        for (byte v : bytes2) {
            System.out.print((char)v);
        }
        System.out.println();

        // 采用指定字符编码方式，进行编码。
        String s4 = "你好，树先生";
        byte[] gbks = s4.getBytes(Charset.forName("GBK"));  // encode
        //byte[] gbks = s4.getBytes("GBK");

        // 将以上的byte[]数组再转换成字符串。（解码）
        String s5 = new String(gbks, Charset.forName("GBK"));  // decode
        //String s5 = new String(gbks, Charset.forName("UTF-8"));
        System.out.println(s5);


        // 4.通过char数组来创建字符串
        char[] chars = new char[] {'a', 'b', 'c', 'd', 'e'};
        // 4.1把char数组全部元素作为字符串的内容来创建字符串
        String str6 = new String(chars); // 存储内容："abcde"

    }
}
