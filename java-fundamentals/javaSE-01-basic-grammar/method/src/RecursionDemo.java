public class RecursionDemo {
    public static void main(String[] args) {
        System.out.println(sumTo(4));
    }

    static int sumTo(int n) {
        if (n == 0) {
            return 0; // 递归到 0 时结束。
        }
        return n + sumTo(n - 1);
    }
}
