/*
    1. final修饰的类不能被继承
    2. final修饰的方法不能被覆盖   // 也就是不能重写
    3. final修饰的变量，一旦赋值不能重新赋值
    4. final修饰的实例变量必须在对象初始化时手动赋值  // 不能使用系统的默认值，必须手动
    5. final修饰的实例变量一般和static联合使用：称为常量
    6. final修饰的引用，一旦指向某个对象后，不能再指向其它对象。但指向的对象内部的数据是可以修改的。
 */

public class FinalTest {
    public static void main(String[] args) {
        final int i = 1;
//        i = 2; // ERROR

        final User user = new User();
        user.age = 2;

//        这个做法是 ok 的

    }
}

final class A {
    final int i = 0;
    A(int i) {
//        this.i = 1;  不可以
    }
}

//class MyString extends String { } // 不能被继承  因为 String 使用 final 修饰

class User {
    public int age = 0;
}
