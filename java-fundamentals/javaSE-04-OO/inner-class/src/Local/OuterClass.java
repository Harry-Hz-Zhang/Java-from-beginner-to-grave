package Local;

/*
    关于局部内部类:
        1. 局部内部类定义在方法体（或代码块）内部，和局部变量是一个级别的。
        2. 局部内部类只在声明它的方法体（或代码块）内部有效，出了这个方法就看不到了。
        3. 局部内部类不能使用 public / private / protected 这些访问控制权限修饰符，
           因为它不是类的成员，不是成员就谈不上成员访问权限。
        4. 方法体代码有顺序要求：必须先声明局部内部类，再使用它。
        5. 局部内部类可以访问外部类的静态成员，也能访问方法里的局部变量。
        6. 局部内部类访问的局部变量必须满足「effectively final」（等效 final）:
           变量声明并赋值之后，就不能再重新赋值，否则无法被内部类捕获。
           原因：局部变量存在栈帧里，方法执行完栈帧就销毁了，
                 而内部类对象的生命周期可能比方法更长。
                 编译器采用「值捕获」的方式，把局部变量的值复制一份存到内部类对象里。
                 如果允许之后重新赋值，内部类看到的就一直是那份旧拷贝，语义上说不通。
           注意：Java 8 之前要求显式写 final 关键字；Java 8 开始放宽为 effectively final，
                 只要求「赋值一次后不再改变」，不再强制写 final（所以 i 前面没有 final 也能编译）。
 */
public class OuterClass {
    private static int staticVar = 2;

    public static void staticMethod() {
        System.out.println("staticMethod");
    }

    public static void m() {
        // 局部变量：被局部内部类访问，所以必须「effectively final」，不能重新赋值。
        int i = 100;
        System.out.println("i = " + i);

        // 不能写下面这行代码，写了 i 就不是 effectively final，局部内部类就访问不到它了。
        // i = 200;

        // 报错：方法体代码有顺序要求，局部内部类必须先声明再使用。
        // InnerClass innerClass2 = new InnerClass();

        // 局部内部类
        class InnerClass {
            public void doSome() {
                // 访问外部的局部变量：编译器会把 i 的值拷贝一份放进这个内部类对象里
                System.out.println("i = " + i);

                // 访问外部类的静态成员
                System.out.println(staticVar);
                staticMethod();
            }
        }

        // 为什么不能重新赋值，为什么 i 前面有 final？
        // 取消下面这行的注释会编译报错：
        // local variables referenced from an inner class must be final or effectively final
        // i = 300;

        // 创建对象调用方法
        InnerClass innerClass = new InnerClass();
        innerClass.doSome();
    }

    public static void main(String[] args) {
        OuterClass.m();
    }
}
