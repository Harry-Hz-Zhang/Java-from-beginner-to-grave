package Static;
/*
    1.这个例子主要讲解的是静态内部类。
    2.什么内部类？
        类当中嵌套一个类，被嵌套的类叫做内部类。
    3.什么时候使用内部类？
        当某个类只服务于另一个类，且需要访问其外部类的私有成员时，就需要使用内部类。
    4.关于静态内部类。
        4.1 静态内部类和静态变量是一个级别的。
        4.2 对于静态内部类来说：访问控制权限修饰符都是可用的。
        4.3 对于静态内部类来说，内部类中定义静态的实例的都可以。
        4.4 静态类中「不能直接访问」外部类中 instance 的数据 / 方法
 */

public class OuterClass {
    private int instanceVar = 1;
    public void instanceMethod() {
        System.out.println("instanceMethod");
    }
    private static int staticVar = 2;

    public static void staticMethod() {
        System.out.println("staticMethod");
    }

    // 静态内部类
    private static class InnerClass {
        // 静态类 == 静态变量， instance 没有创建，所以内部无法使用 instance method

        // 静态方法
        public static void innerStaticMethod() {
            System.out.println("innerStaticMethod");

            // System.out.println(instanceVar);
            // instanceMethod();

            System.out.println(staticVar);
            staticMethod();
        }

        // 实例方法
        public void innerInstanceMethod() {
            System.out.println("innerInstanceMethod");

            // System.out.println(instanceVar);
            // instanceMethod();

            System.out.println(staticVar);
            staticMethod();
        }
    }


    public static void main(String[] args) {
        OuterClass.InnerClass.innerStaticMethod();

        OuterClass.InnerClass o = new OuterClass.InnerClass();
        o.innerInstanceMethod();
    }
}
