/*
 * 继承作用？
 * 1. 基本作用：代码复用
 * 2. 重要作用：有了继承，才有了方法覆盖和多态机制。
 *
 * 继承在java中如何实现？
 * 1. [修饰符列表] class 类名 extends 父类名{}
 * 2. extends翻译为扩展。表示子类继承父类后，子类是对父类的扩展。
 *
 * 继承相关的术语：当B类继承A类时
 * 1. A类称为：父类、超类、基类、superclass
 * 2. B类称为：子类、派生类、subclass
 *
 * Java只支持单继承，一个类只能 “直接” 继承一个类。
 *
 * Java不支持多继承，但支持多重继承（多层继承）。
 *
 * 子类继承父类后，除“私有”的不支持继承、“构造方法”不支持继承。其它的全部会继承。
 */
public class Test {
    public static void main(String[] args) {
        C c = new C();
        c.a();
    }
}

class A {
    public void a(){
        System.out.println("a....");
    }
}

class B extends A {
    public void b(){
        System.out.println("b....");
    }
}

// C 直接继承的是 B, 但C也间接继承了 A
class C extends B {

}
