public class TryCatchDemo02 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        try {
            // 获取元素的值，可能会抛出异常对象
            int value = arr[100];
            System.out.println("value:" + value);
            return; // 添加return;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.exit(0);
            return; // 添加return;
        } finally {
            // 在try或catch中添加return操作，finally块中的代码依旧会执行
            System.out.println("执行finally"); // 执行
        }
    }
}

// 这样就什么也不输出了
