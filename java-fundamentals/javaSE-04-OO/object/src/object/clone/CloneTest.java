package object.clone;

/*
    关于Object类中的clone()方法：
        1. 克隆是干什么的？
            将对象复制一份。
        2. 目的是什么？
            保护原始对象内存不被修改。
        3. Object类当中对clone()方法已经提供了默认的实现:

            protected native Object clone() throws CloneNotSupportedException;

            这是一个native方法，属于JNI技术，本地方法调用，调用C++动态链接库程序。
 */

public class CloneTest {
    public static void main(String[] args) {
        // 创建User对象
        User user = new User(20);

        // 克隆一个新对象
        // 第一次编译报错的原因是: protected修饰符导致的。protected修饰的只能在子类的类体当中访问。当然也可以在本类中、同包下。
        // 怎么解决第一次的编译错误呢？在User类中重写 clone() 方法，内部调用 super.clone() 仍然使用Object克隆逻辑。
        // 重写之后，采用在同一个包下解决了protected的问题，或者可以将protected重写的时候修改为public。

        Object user_;
        try {
            user_ = user.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        // 但是修改之后还是有编译报错的问题
        // 因为方法执行中可能会产生异常「编译器异常」，程序员必须得处理，不处理就会报错，


        if (user_ instanceof User u) {
            System.out.println(user);
            System.out.println(u);
        }
    }
}