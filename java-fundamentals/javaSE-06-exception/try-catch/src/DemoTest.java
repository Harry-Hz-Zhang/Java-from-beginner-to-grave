class Demo {
    public static int getV(int[] arr, int idx) throws Exception {
        // 判断arr是否为null
        if(null == arr)
            throw new NullPointerException("对象arr不能为null");
        // 判断索引是否大于等于arr.length
        if(idx < 0 || idx >= arr.length)
            throw new ArrayIndexOutOfBoundsException("索引越界异常");
        // 返回元素值
        return arr[idx];
    }
}

public class DemoTest {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        try {
            int v = Demo.getV(a, 100);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        } catch (ArrayIndexOutOfBoundsException e) {// 索引索引越界异常
            // 获取异常信息
            System.out.println("msg:" + e.getMessage());
            // 输出栈异常
            e.printStackTrace();
        }
        // 多catch的时候，父类异常的catch应该放在最下面！！！
        catch (Exception e) {  // 索引小于0异常
            // 获取异常信息
            System.out.println("msg:" + e.getMessage());
            // 输出栈异常
            e.printStackTrace();
        }
    }
}
