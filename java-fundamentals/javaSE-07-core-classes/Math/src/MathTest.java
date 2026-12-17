/**
 * Math 是一个工具类，其构造方法都是 private 的
 */

public class MathTest {
    public static void main(String[] args) {
        System.out.println(Math.PI);

        // 地板取整
        System.out.println(Math.floor(12.96)); // 输出：12.0
        // 天花板取整
        System.out.println(Math.ceil(12.16));  // 输出：13.0
        // 四舍五入取整
        System.out.println(Math.round(12.56)); // 输出：13

        // 获取两个数的最大值
        System.out.println(Math.max(12.0, 5)); // 输出：12.0

        // 获取两个数的最小值
        System.out.println(Math.min(12.0, 5.0)); // 输出：5.0

        // 取绝对值
        System.out.println(Math.abs(-11.2)); // 输出：11.2
        // a的b次方幂
        System.out.println(Math.pow(2, 3));  // 输出：8.0
        // 开平方根
        System.out.println(Math.sqrt(9.0));  // 输出：3.0

        // 获取区间为[1, 10]的随机整数（方式一）
        double num1 = Math.ceil(Math.random() * 10);

        // 获取区间为[1, 10]的随机整数（方式二）
        int num2 = (int)(Math.random() * 10 + 1);
    }
}