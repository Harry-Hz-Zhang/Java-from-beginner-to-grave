/**
 * 静态代码块
 *      1. 语法格式:
 *          static {}
 *      2. 一个类中可以编写多个，但一般写一个就够了。
 *      3. 静态代码块在类加载时执行，并且只执行一次。
 *      4. 静态代码块遵循自上而下的顺序执行。
 *      5. 静态代码块什么时候用？
 *          静态代码块是Java语言为程序员预留的特殊时机。什么时机？类加载时机。
 *          如果自己需要在类加载时刻执行一段代码，那么可以将这段代码放到静态代码块当中。
 *          例如JDBC中的注册驱动。（注册驱动只需要在服务器启动阶段注册一次，因此静态代码块是一个绝佳选择）
 *      6. 静态代码块的执行顺序是取决于静态代码块的上下顺序
 */
public class StaticTest04 {

    static {
        System.out.println("2");
    }
    public static void main(String[] args) {
        System.out.println("hello");
    }
    static {
        System.out.println("1");
    }


}
