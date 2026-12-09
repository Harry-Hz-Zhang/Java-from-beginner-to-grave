package featuren.ew;

/*

    Java8之后，接口中允许出现默认方法和静态方法(JDK8新特性)，默认方法必须实现
      a. 引入默认方式是为了解决接口演变问题：接口可以定义抽象方法，但是不能实现这些方法。
         所有实现接口的类都必须实现这些抽象方法。
         这会导致接口升级的问题：当我们向接口添加或删除一个抽象方法时，这会破坏该接口的所有实现，并且所有该接口的用户都必须修改其代码才能适应更改。
         这就是所谓的"接口演变"问题。
      b. 引入的静态方法只能使用本接口名来访问，无法使用实现类的类名访问。

    JDK9之后允许接口中定义私有的实例方法（为默认方法服务的）和私有的静态方法（为静态方法服务的）。
 */

public class Test {
    public static void main(String[] args) {
        A.staticMethod();

        C c = new C();
//        c.staticMethod(); // X
    }
}

class B implements A {
    @Override
    public void m1() { }
    @Override
    public void m2() { }
    @Override
    public void m3() { }
}

class C implements A {
    @Override
    public void m1() { }
    @Override
    public void m2() { }
    @Override
    public void m3() { }
    @Override
    public void defaultMethod() {
        A.super.defaultMethod();
    }
}
