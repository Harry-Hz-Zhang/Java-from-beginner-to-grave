/*
    1. 接口（interface）在Java中表示一种规范或契约，它定义了一组抽象方法和常量，用来描述一些实现这个接口的类应该具有哪些行为和属性。接口和类一样，也是一种引用数据类型。
    2. 接口怎么定义？[修饰符列表] interface 接口名{}
    3. 接口没有构造方法，也不能直接创建接口的实例。
    4. 接口中的字段隐式带有 public static final，并且声明时必须初始化。接口中的抽象方法隐式带有 public abstract。
    5. 接口和接口之间可以多继承。
    6. 类和接口的关系我们叫做实现（这里的实现也可以等同看做继承）。使用implements关键字进行接口的实现。
    7. 一个非抽象的类实现接口必须将接口中所有的抽象方法全部实现。
    8. 一个类可以实现多个接口。语法是：class 类 extends 父类 implements 接口A,接口B{}
    9. Java8之后，接口中允许出现默认方法和静态方法(JDK8新特性)
      a. 引入默认方式是为了解决接口演变问题：接口可以定义抽象方法，但是不能实现这些方法。所有实现接口的类都必须实现这些抽象方法。这会导致接口升级的问题：当我们向接口添加或删除一个抽象方法时，这会破坏该接口的所有实现，并且所有该接口的用户都必须修改其代码才能适应更改。这就是所谓的"接口演变"问题。
      b. 引入的静态方法只能使用本接口名来访问，无法使用实现类的类名访问。
    10. JDK9之后允许接口中定义私有的实例方法（为默认方法服务的）和私有的静态方法（为静态方法服务的）。
    11. 所有的接口隐式的继承Object。因此接口也可以调用Object类的相关方法。
 */

public class TestInterface01 {
    public static void main(String[] args) {
        System.out.println(MyInterface.MATH_PI);
        C f = new F();
        f.a();
        f.b();
        f.c();

        // 向下转型避免使用 ClassCastException 异常
        // 使用 instanceof 进行判断

        if (f instanceof F ff) {
            ff.f();
        }
    }
}

interface MyInterface {
    // 接口不能声明构造方法。
    // public MyInterface() {}

    // 抽象方法（完整写法）
    public abstract void m1();

    // 抽象方法（简写），可以省略 public abstract。
    void m2();

    // 取消注释会报错：抽象方法不能有方法体。
    // void m3() {}

    // 完整写法：
    public static final int i1 = 1;
    // 简略写法：
    int i2 = 2;
    double MATH_PI = 3.1415926;
}


interface A {
    void a();
}

interface B {
    void b();
}

// 实际上这里面有 3 个接口函数
interface C extends A, B {
    void c();
}

// 类本身如果是抽像的，实现接口之后，可以选择不实现抽线方法
abstract class D implements A, B, C {  // implements类似于继承

}

// 所以要么去实现，要么就是抽象类

// 单继承，多实现
class E extends Object implements A, B {
    @Override
    public void a() { }

    @Override
    public void b() { }
}

class F implements C {
    @Override
    public void a() {
        System.out.println("a");
    }

    @Override
    public void b() {
        System.out.println("b");
    }

    @Override
    public void c() {
        System.out.println("c");
    }

    public void f() {
        System.out.println("f");
    }
}