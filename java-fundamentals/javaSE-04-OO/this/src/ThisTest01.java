/**
 * 1. this是一个关键字。
 * 2. this出现在实例方法中，代表当前对象。语法是：this.
 * 3. this本质上是一个引用，该引用保存当前对象的内存地址。
 * 4. 通过“this.”可以访问实例变量，可以调用实例方法。
 * 5. this存储在：栈帧的局部变量表的第0个槽位上。
 * 6. this. 大部分情况下可以省略，用于区分局部变量和实例变量时不能省略。
 * 7. this不能出现在静态方法中。
 * 8. “this(实参)”语法：
 *   a. 只能出现在构造方法的第一行。
 *   b. 通过当前构造方法去调用本类中其他的构造方法。
 *   c. 作用是：代码复用。  ->   无参数之中
 */
public class ThisTest01 {

    // 实例对象才能访问实例变量
    int count = 0;

    // 调用实例方法的时候肯定有实例对象，所以可以访问实例变量
    public void test() {
        System.out.println(count);
    }

    public static void main(String[] args) {
//        System.out.println(this);  // 静态方法中不能出现

//        如何整成完整的方式访问 m1 方法呢？
        ThisTest01.m1();

//        "类名." 什么时候可以省略？
//        main 和 m1 在同一个类中就可以（调用方法 和 被调用方法）
        m1();
    }

    public static void m1() {
//        this 出现在方法中表示“当前对象”
//        什么是当前对象？
//          调用 m1() 的方法的那个对象就是当前对象
//        System.out.println(this);  // 静态方法中不能出现


    }
}
