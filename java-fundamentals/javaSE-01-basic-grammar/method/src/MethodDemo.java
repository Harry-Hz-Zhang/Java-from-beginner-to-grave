public class MethodDemo {
    public static void main(String[] args) {
        System.out.println(add(2, 3));
        System.out.println(add(2, 3, 4));
    }

    static int add(int a, int b) {
        return a + b;
    }

    // 方法名相同，参数个数不同，因此构成重载。
    static int add(int a, int b, int c) {
        return a + b + c;
    }
}
