public class StaticTest03 {
    int count = 0;
    static int static_count = 0;

    public static void main(String[] args) {
        StaticTest03 test = new StaticTest03();
        System.out.println(test.count);
        System.out.println(static_count);  // 自动补充 类名.
    }

    public void main() {
        System.out.println(count);
        System.out.println(static_count);
    }
}
