/*

    异常的本质其实也是 **类与对象**

 */

public class Test {
    public static void main(String[] args) {
//        test01();
    }
    public static void test01() {
        int x = 3 / 0;  // -> 异常可以让程序更加健壮  -> 因为改进了
        // 除数为 0 的时候  JVM 底层进行了 throw new ArithmeticException("/ by zero")
        System.out.println("x:" + x);
    }

    /**
     * 1. jdk内置了很多异常类，异常类的老祖宗：java.lang.Throwable，翻译为：可抛出的。
     * 2. jdk内置的异常类通常是不够用的，因此异常类也是可以自定义的。（后面再说）
     * 3. 在Java当中，怎么创建异常对象，怎么让异常发生？
     *      异常类：是一个类。
     *      异常对象怎么创建：调用构造方法来创建对象。
     *
     *      怎么让异常发生呢？throw 关键字，叫做抛出异常，让异常发生。
     */
    public static void test02() {

        /*
            两种方式手动 throw 异常
         */

        //        NullPointerException e = new NullPointerException();
        //        throw e;
        //        throw new NullPointerException();

        throw new ArithmeticException("/ by zero");
    }

    public static void test03() {
        //        String s = null;
        //        s.toString();
        try {
            String s = null;
            s.toString();
        } catch (NullPointerException e) {
            System.out.println("空指针异常");
        }
    }

    public static void test04() {
        User user = new User();

        try {
            user.clone();
            // clone 会返回这个异常，所以必须处理，要么 throw 要么 try-catch
            // 编译时异常必须在代码的阶段就要进行处理
            // Exception 及其子类（不包含运行异常），统称为编译时异常

            // 如果是 NullPointerException 则可以不处理
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

        user.test();
        // 不用处理
    }
}
