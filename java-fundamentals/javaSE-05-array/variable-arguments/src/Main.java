/*
    可变参数的特点：
        1. 在形参列表中，可变参数最多只能有一个（0或1），并且只能出现在形参列表的最后面。
        2. 在方法体中，我们可以把可变参数当成数组来使用，可变参数本质上就是一个数组。
 */

public class Main {
    public static void main(String[] args) {
        System.out.println(add(1, 2));   // 输出：3
        System.out.println(add(1, 2, 3));  // 输出：6
        System.out.println(add(1, 2, 3, 4, 5, 6, 7, 8, 9));  // 45

        int[] arr = {3, 4, 5, 6, 7, 8, 9};
        System.out.println(add(1, 2, arr));  // 45
    }
    // 可变参数函数
    public static int add(int a, int b, int... arr) {
        int sum = a + b;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}