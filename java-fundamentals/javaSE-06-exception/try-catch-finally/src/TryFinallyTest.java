public class TryFinallyTest {
    // 抛出Exception异常
    public static void main(String[] args) throws Exception {
        try {
            // 非运行时异常，如果没有用catch捕获，那么应该在方法上声明异常
            throw new Exception("自定义异常");
        } finally {
            // 关闭资源操作。。。
        }
    }
}
