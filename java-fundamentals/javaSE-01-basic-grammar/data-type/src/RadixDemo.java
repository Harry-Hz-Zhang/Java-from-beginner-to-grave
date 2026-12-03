public class RadixDemo {
    public static void main(String[] args) {
        System.out.println(0b1010); // 二进制。
        System.out.println(012);    // 八进制。
        System.out.println(10);     // 十进制。
        System.out.println(0xA);    // 十六进制。

        System.out.println(Integer.toBinaryString(-1)); // int 类型的 -1 用补码表示时，32 位都是 1。
    }
}
