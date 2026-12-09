package object.equals;

public class StringTest {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";
        System.out.println(s1 == s2); // true

        String x = new String("abc");
        String y = new String("abc");
        System.out.println(x == y); // false
        // 只要使用了 new 关键字来创建字符串对象，变量 x 和变量 y 指向的内存地址就一定不相同。
        // 虽然字符串常量池里确实只保存了一份 "abc"，但变量 x 和变量 y 记录的并不是常量池里的地址，
        // 而是各自在堆内存（Heap，用来存放普通对象实例的内存区域）中新开辟的对象地址。

        System.out.println(x.equals(y)); // true
        // 因为已经重写了
    }
}
