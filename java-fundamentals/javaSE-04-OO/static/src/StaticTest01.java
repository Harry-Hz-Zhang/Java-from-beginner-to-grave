/*
    关于Java中的static关键字：
        1. static 是一个关键字，翻译为：静态的
        2. static 修饰的方法叫做静态方法：使用  类名.方法名(实参列表)   来调用。
        3. static 修饰的变量叫做静态变量：使用  类名.变量名   来访问。
        4. 所有静态的都是类相关的，无需造对象即可访问。
 */
public class StaticTest01 {
    static int count = 0;

    public static void main(String[] args) {
        // 完整的访问方式
        System.out.println(StaticTest01.count);

        // 类名. 可以省略。
        System.out.println(count);

        System.out.println(MyClass.i);

        // 下述写法也是 ok 的：
        StaticTest01 test= new StaticTest01();
        System.out.println(test.count);

        test = null;
        System.out.println(test.count); // 也没有问题
        System.out.println(MyClass.i);
        // 说明和对象一点关系都没有，不用 care 对象
    }
}

class MyClass {
    static int i = 100;
}
