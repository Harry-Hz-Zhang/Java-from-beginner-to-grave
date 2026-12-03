/**
 * 关于Java中的构造方法:
 *      1. 构造方法，又叫做构造函数。英语单词: constructor
 *      2. 构造方法的作用?
 *          创建对象，以及对对象属性初始化。
 *      3. 构造方法如何定义?
 *          [修饰符列表] 构造方法名(形式参数列表){
 *              构造方法体;
 *          }
 *      4. 构造方法如何调用?
 *          new 构造方法名(实际参数列表);
 *      5. 构造方法的方法名必须和类名保持一致。
 *      6. 关于构造方法的返回值?
 *          构造方法在定义的时候不需要指定返回值类型。也不需要写 void。
 *          但实际上它是有返回值，并且在构造方法体当中也不需要编写"return 值"这样的语句。
 *          返回的是什么？对象在堆内存当中的内存地址。
 *      7. 一个类当中如果没有显示的提供任何构造方法，系统会默认提供一个无参数的构造方法。
 *      但只要程序员显示的提供了一个构造方法，系统则不再提供默认的无参数构造方法。
 *      因此，为了保证无参数构造方法是存在，建议程序员手动的将无参数构造方法定义出来。
 *      8. 一个类中可以定义多个构造方法，构造方法之间构成重载（构造方法支持重载）
 *      9. 构造方法执行原理?
 *          9.1 构造方法的执行分为两个阶段: 对象的创建和对象的初始化。这两个阶段不能颠倒，也不可分割（原子性）
 *          9.2 在Java中，当我们使用关键字new时，就会在内存中创建一个新的对象，虽然对象已经被创建出来了，
 *          但还没有被初始化。而初始化则是在执行构造方法体时进行的
 *          9.3 new执行时，立即在堆内存中开辟空间，并且给所有属性赋默认值，这个时候就完成了第一步: 对象的创建。
 *          9.4 先执行构造代码块，再执行构造方法体，整个这个过程就是第二步: 对象的初始化。
 *          9.5 对象的创建完成了什么？在堆中开辟空间，并且给属性赋默认值。
 *          9.6 对象的初始化完成了什么？从构造代码块开始就进入了初始化阶段，这个过程其实就是手动给属性赋值。
 */
public class User {

    private String name;
    private int age;
    private String email;

    public User() {
        System.out.println("User");
    }

    // 构造代码块
    {
        System.out.println(this.name);
        System.out.println("构造代码块执行结束");
    }
    public User(String name, int age, String email) {
        System.out.println("构造方法开始执行");
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
