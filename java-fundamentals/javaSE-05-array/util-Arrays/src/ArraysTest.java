import java.util.Arrays;

/**
 * 1. 在JDK类库当中提供了一个便捷的工具类：java.util.Arrays（方便数组的操作）
 * 2. 这个工具类构造方法是私有化的，因为工具类中所有的方法都是静态的，调用时不需要new对象。
 * 3. 需要掌握的数组工具类中的方法：
 *      public static String toString(Type[] arr)
 *
 *      public static boolean equals(Type[] a1, Type[] a2)
 *
 *      public static void sort(Type[] arr)
 *
 *      public static int binarySearch(Type[] arr, Type key)
 *
 *      public static void fill(Type[] a, Type val)
 *
 *      public static Type[] copyOf(Type[] original, Type newLength)
 *
 */

public class ArraysTest {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};

        String s = Arrays.toString(arr);
        System.out.println(s);

        int[] arr2 = {1, 2, 3, 4};
        System.out.println(Arrays.equals(arr, arr2));

        String[] names1 = {"jack", new String("tom"), "jerry"};
        String[] names2 = {new String("jack"), new String("tom"), "jerry"};

        System.out.println(Arrays.equals(names1, names2));  // 字符串已经重写了 equals 方法了
        // 所以输出的也是 true

        int[] a = {4, 3, 2, 1, 5, 6, 9, 10};
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.binarySearch(a, 3));

        Arrays.fill(a, 1);
        System.out.println(Arrays.toString(a));
        Arrays.fill(a, 2, 3, 2);
        System.out.println(Arrays.toString(a));


        int[] b = {10 ,20, 30, 40, 50, 1000, 0, 1};
        var c = Arrays.copyOf(b, b.length - 1);
        var d = Arrays.copyOfRange(b, 1, 2);

        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
        System.out.println(Arrays.toString(d));
    }
}
