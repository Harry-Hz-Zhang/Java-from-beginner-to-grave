package com.harry;

import java.util.Arrays;
import java.util.Locale;

// String 类的常用方法： 转化类

// String 不建议使用 + 或者 concat 的方式进行拼接，因为消耗内存
// 建议使用 StringBuilder 和 StringBuffer
public class StringTest04 {
    public static void main(String[] args) {
        // char[] toCharArray(): 将字符串转换成 char[] 数组
        char[] chars = "hello，树先生".toCharArray();
        for (char c : chars) {
            System.out.println(c);
        }
        // 拆分
        String[] strs = "2026-12-10".split("-");
        System.out.println("strs.length: " + strs.length);
        for (String s : strs) {
            System.out.println(s);
        }

        // 数组 -> String
        System.out.println(Arrays.toString(strs));

        // 大小写转化
        String str1 = "AaBbCc";
        String upperStr1 = str1.toUpperCase();
        String lowwerStr1 = str1.toLowerCase();
        System.out.println(upperStr1 + '\n' + lowwerStr1);

        // 去除空白
        String str2 = "  " + str1 + "     " + str1 + "        ";
        System.out.println(str2);
        System.out.println(str2.trim());

        // 截取 subString
        String str = "hello world";

        // 从索引 beginIndex(包含) 开始截取，一直截取到字符串末尾
        String subStr1 = str.substring(3);
        System.out.println(subStr1); // 输出："lo world"

        // 从索引 beginIndex(包含) 开始截取，到endIndex(不包含)结束
        String subStr2 = str.substring(3, 8);
        System.out.println(subStr2); // 输出："lo wo"
        /*
        1. 在substring(int beginIndex)方法中，如果 beginIndex的值为负或大于字符串长度，则抛出IndexOutOfBoundsException异常。
        2. 在substring(int beginIndex, int endIndex)方法中，如果beginIndex为负，或endIndex大于字符串长度，
            或beginIndex大于endIndex，则抛出IndexOutOfBoundsException异常。
         */

        String str3 = "CD and harry";
        // 替换字符串中的符合条件的字符
        String newStr1 = str3.replace('D', '都');
        // 输出："C都 and harry"
        System.out.println(newStr1);
        // 替换字符串中所有符合条件的子字符串
        String newStr2 = str3.replace("CD", "成都");

        // 输出："成都 and harry"
        System.out.println(newStr2);

        System.out.println("string".contains("string"));
        String res = (new String("harry")).replace("ha", "HA");
        System.out.println("res: " + res );
    }
}
