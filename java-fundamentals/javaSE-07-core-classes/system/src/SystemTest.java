import java.util.Arrays;
import java.util.Scanner;

public class SystemTest {
    public static void main(String[] args) {
        System.out.println("h");
        System.err.println("H");
        Scanner sc = new Scanner(System.in);

        System.out.println(System.currentTimeMillis());
        // 建议 FullGC（不要轻易调用这个方法，因为FullGC 会导致 STW）
        System.gc();

        // System.exit(0);

        // 数组拷贝
        int[] a = {1, 2, 3};
        int[] d = new int[a.length * 2 + 1];
        System.arraycopy(a, 0, d, 0, a.length);

        System.out.println(Arrays.toString(d));

        System.out.println(System.nanoTime());

        System.out.println(System.getenv());
        System.out.println(System.getenv("Path"));

        System.out.println(System.getProperties());
    }
}
