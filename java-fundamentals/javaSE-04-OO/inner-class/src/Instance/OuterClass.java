package Instance;

/*
    关于实例内部类:
        1. 实例内部类和实例变量是一个级别的。
        2. 实例内部类中可以定义静态方法以及实例方法。
        3. 实例内部类当中静态方法的话，不能直接访问外部类实例相关的数据，但是静态的可以。
        4. 实例内部类当中实例方法的话，可以直接访问外部类所有的。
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

    private class InnerClass {
        // 静态类 == 静态变量， instance 没有创建，所以内部无法使用 instance method

        // 静态方法
        public static void innerStaticMethod() {
            System.out.println("innerStaticMethod");
//            System.out.println(instanceVar);  // 静态上下文中 无法访问实例相关的数据
//            instanceMethod();

            System.out.println(staticVar);
            staticMethod();
        }

        // 实例方法
        public void innerInstanceMethod() {
            System.out.println("innerInstanceMethod");
            System.out.println(instanceVar);
            instanceMethod();
            System.out.println(staticVar);
            staticMethod();
        }
    }

    public static void main(String[] args) {
        OuterClass.InnerClass.innerStaticMethod();
        OuterClass.InnerClass innerClass = new OuterClass().new InnerClass();

        innerClass.innerInstanceMethod();
    }
}
