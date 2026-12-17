/*
    关于正则表达式：
        1. 为什么正则表达式安排在这里？
            因为String类中的相关方法支持正则表达式。

        2. 什么是正则表达式？有什么用？
            正则表达式不属于java，属于所有的编程语言。通用的。
            正则表达式：Regular Expression
            在JS当中使用最多。
            正则表达式主要是做字符串模式/格式匹配的。
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // String类中的 replace 方法不支持正则表达式
        String s1 = "abcdefabcdefabcdef";
        String s2 = s1.replace("abc", "");
        System.out.println(s2);

        // String类中的 replaceAll 方法是支持正则表达式
        // 请将一个字符串当中所有的数字清除
        String s3 = "122fd323j4s4k543a4l3j5f43k65d46l54s376ja76k54l6543f65d4";
        String s4 = s3.replaceAll("\\d", ""); // -> \d
        System.out.println(s4);

        // String 中的 split 也是支持正则的
        String s5 = "xyz123,dsafbui62741asdb9741";
        String[] ss = s5.split("[0-9]{3}");
        for (String s : ss) {
            System.out.println(s);
        }
        // String类中的 matches 方法也是支持正则表达式的

        // 做字符串格式匹配的。
        String emailRegExp = "^[a-zA-Z0-9_%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        Scanner s = new Scanner(System.in);
        System.out.print("请输入邮箱地址：");
        String userInputEmail = s.next();

        // 判断是否合法
        boolean flag = userInputEmail.matches(emailRegExp);
        if (flag) {
            System.out.println("邮箱地址合法");
        } else {
            System.out.println("邮箱地址不合法");
        }
    }
}
