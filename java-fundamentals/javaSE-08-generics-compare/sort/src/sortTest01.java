import java.util.Arrays;

public class sortTest01 {
    public static void main(String[] args) {
        // int[] 的数组，通过 Arrays 工具类中的 sort 方法可以对其进行排序。
        int[] arr = {10, 100, 90, 80, 5, 200};
        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr)); // [5, 10, 80, 90, 100, 200]

        // 对 String 可以排序吗？
        // 可以：按照字典的顺序排序。
        String[] names = {"back", "cucy", "dom", "allen"};
        Arrays.sort(names);
        for (String name : names) {
            System.out.println(name);
        }

        // 对 Integer 可以排序吗？
        Integer i1 = Integer.valueOf(100);
        Integer i2 = Integer.valueOf(200);
        Integer i3 = Integer.valueOf(300);
        Integer i4 = Integer.valueOf(10);
        Integer i5 = Integer.valueOf(500);

        // 可以：Integer 实现了 Comparable，Arrays.sort 会按数值大小排序
        Integer[] arr2 = {i1, i2, i3, i4, i5};
        Arrays.sort(arr2);
        System.out.println(Arrays.toString(arr2));
    }
}
