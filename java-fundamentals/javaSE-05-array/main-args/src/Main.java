// main方法形参: args
// args是一个 String[] 字符串数组。
// args默认情况下是一个长度为 0 的字符串数据。
// args是干啥的？用来接收命令行参数的，增强和用户的交互。

// 例如: java Main 参数1 参数2 参数3

public class Main {
    public static void main(String[] args) {
        System.out.println("main's args数组中元素的个数: " + args.length);
    }
}