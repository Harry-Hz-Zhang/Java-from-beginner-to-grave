package com.harry;

public class StringBufferTest02 {
    public static void main(String[] args) {
        /*
            初始化的方式
         */
        StringBuffer sb1 = new StringBuffer(128);
        StringBuffer sb2 = new StringBuffer("hello");

        /*
            append(Type data)方法，拼接字符串 append 和 join
         */
        // 传统的 String 的 join 方式
        String[] ss = {"1", "harry", "42", "@"};
        String res = String.join("-", ss);
        System.out.println(String.join(" ", res.split("[\\d]{1,}")));

        System.out.println(res);
        for (String s : ss) {
            sb1.append(s);
            if (s != ss[ss.length - 1]) {
                sb1.append("-");
            }
        }
        System.out.println(sb1);

        /*
            insert(int offset, Type data)方法，将内容插入到指定索引位置的可变字符串中
         */
        // 创建一个可变字符容器，用来存放数据
        StringBuffer sb = new StringBuffer("hello world");
        // 字符串插入
        sb.insert(2, "AAA");
        System.out.println(sb); // 输出："heAAAllo world"
        sb.insert(7, 123);
        System.out.println(sb); // 输出："heAAAll123o world"
        sb.insert(12, true);
        System.out.println(sb); // 输出："heAAAll123o trueworld"

        /*
            delete(int start, int end)方法，删除从start开始到end-1为止的一段字符序列。
            deleteCharAt(int index)方法，删除可变字符串中指定位置的某一个字符。
         */
        // 字符串删除
        sb.delete(2, 10);
        System.out.println(sb); // 输出："heo trueworld"

        sb.deleteCharAt(2);
        System.out.println(sb); // 输出："he trueworld"

        /*
            replace(int start, int end, String str)方法，用字符串str替换从start开始到end-1截止的字符。
         */
        sb.replace(3, 7, "");  // 输出："he world"
        System.out.println(sb);

        /*
            setCharAt(int index, char ch)方法，替换可变字符串中指定索引位置的字符。
         */
        sb.setCharAt(2, 'l');  // 输出："helworld"
        System.out.println(sb);

        /*
            reverse()方法，用于将字符序列逆序。
         */
        sb.reverse();
        System.out.println(sb);  // 输出："dlrowleh"

        /*
            setLength(int newLength)方法，用于设置字符序列的长度。
         */
        sb.setLength(2); // 输出："dl"
        System.out.println(sb);

        /*
            substring(int start, int end) 返回一个新的 String ，其中包含此序列中当前包含的字符的子序列
         */
        System.out.println(sb.substring(0, 1));
    }
}
