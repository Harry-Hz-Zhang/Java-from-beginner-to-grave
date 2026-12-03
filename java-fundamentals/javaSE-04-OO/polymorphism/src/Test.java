/*
    关于面向对象三大特征之一：多态（我们这里先学习多态的基础语法）
        1. 在java的基本数据类型当中，类型和类型之间可以互相转换，包括：自动类型转换（小容量转换为大容量），强制类型转换（大容量转换成小容量）
        2. 在java的引用数据类型当中，类型和类型之间也可以互相转换，包括：向上转型（类似于自动类型转换）、向下转型（类似于强制类型转换）
        3. 父在上、子在下。
            向上转型（UpCasting）：子 => 父 （Cat => Animal）
            向下转型（DownCasting）：父 => 子 （Animal => Cat） 访问的方法是 sub class 中特有的方法
        4. 向下转型前可以用 instanceof 检查对象的实际类型。instanceof Cat c 匹配成功后，可以用 c 调用 Cat 独有的方法。
 */
public class Test {
    public static void main(String[] args) {
        Bird b = new Bird();
        b.move();
        b.sing();


        /*
            java程序分为两个阶段：
                编译阶段：检查语法的过程
                    编译器在编译阶段只知道x变量的类型是 Animal，因此去 Animal.class字节码当中查找 move()方法。
                    然后将其绑定，完成编译，这个过程叫做静态绑定。
                运行阶段：
                    java程序运行的过程中就和堆内存中实际运行的对象有关了，实际new的对象是Cat，在堆当中具体的对象
                    是Cat对象，因此程序在运行的时候就会调用 Cat 对象的 move()方法。这个过程我们叫做动态绑定。

            这个代码就是非常典型的多态代码：
                父类型引用指向子类型对象。
                编译阶段绑父的，运行时绑子的。
         */

        // 向上转型
        Animal x = new Cat();
        x.move(); // 猫在走猫步

        // x.catchMouse(); // 报错了 静态绑定失败了，只去 Animal.class 中寻找了，编译会报错

        // 向下转型
        Cat y = (Cat)x;
        y.catchMouse();

        // 但是有风险：这里运行阶段就会报错
        Animal k = new Bird();
        Cat e = (Cat)k;
        e.catchMouse();  // 这里运行时候就会报错 ClassCastException

        // 可以使用 instanceof  来解决这个问题
        /*
        instanceof运算符的使用
            1. 语法格式：(引用 instanceof 类型)
            2. 执行结果是true或者false
            3. 例如：(a instanceof Cat)
              a. 如果结果是true：表示a引用指向的对象是Cat类型的。
              b. 如果结果是false：表示a引用指向的对象不是Cat类型的。
            4. instanceof 运算符的新语法规则：
         */

        Animal a = new Cat();
        if(a instanceof Cat){
            Cat c = (Cat)a;
            c.catchMouse();
        }
        // 可以写做
        if(a instanceof Cat c){
            c.catchMouse();
        }


    }
}
