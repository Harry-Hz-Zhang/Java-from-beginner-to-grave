// 工具类
class ArraysTool {
    public static int getValue(int[] arr, int index) {
        // 判断arr是否为null
        if(arr == null)
            throw new NullPointerException("对象arr不能为null");
        // 判断索引是否合法
        if(index < 0 || index >= arr.length)
            throw new ArrayIndexOutOfBoundsException("索引不合法");
        // 返回元素值
        return arr[index];
    }
}

/*
    即使在try或catch中添加return，finally中的代码都会执行，
    除非调用System.exit(0);做退出虚拟机的操作，这样finally中的代码才不会执行。
 */


/**
 * 异常对象的常用方法
 *     1. 在catch语句块当中，不要空白，禁止空白，因为空白之后，程序出现异常，无法被发现。
 *     2. 在catch语句块当中我们一般是怎么处理这个异常？
 *         第一种方式：e.printStackTrace() 打印异常堆栈追踪信息。
 *         第二种方式：可以将捕获到的异常，进行二次包装，然后将包装之后的异常继续上抛。
 */

// 测试类
public class TryCatchDemo {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};
        try {
            // 获取元素的值，可能会抛出异常对象
            int value = ArraysTool.getValue(arr, -2);
            System.out.println("value:" + value); // 不执行
        } catch (NullPointerException e) { // 空指针异常
            // 获取异常信息
            System.out.println("msg:" + e.getMessage());
            // 输出栈异常
            e.printStackTrace();
        } catch (ArrayIndexOutOfBoundsException e) { // 索引不合法异常
            // 获取异常信息
            System.out.println("msg:" + e.getMessage());
            // 输出栈异常
            e.printStackTrace();
        } finally {
            // 无论异常是否发生，都需要执行finally中的代码。
            // finally块中的代码一般用于释放资源。
            System.out.println("执行finally");
        }
        // 无论是否发生异常，该代码都执行
        System.out.println("over"); // 执行
    }
}