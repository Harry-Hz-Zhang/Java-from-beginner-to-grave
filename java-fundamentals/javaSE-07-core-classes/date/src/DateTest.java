public class DateTest {
    public static void main(String[] args) {
        long l = System.currentTimeMillis();
        for (int i = 1; i <= 10000; i++) {
            System.out.println(" ");
        }
        long r = System.currentTimeMillis();
        System.out.println((r - l) + "ms");
    }
}
