/*
    1. super关键字和this关键字对比来学习。this代表的是当前对象。super代表的是当前对象中的父类型特征。
    2. super不能使用在静态上下文中。
    3. “super.”大部分情况下是可以省略的。什么时候不能省略？
      a. 当父类和子类中定义了相同的属性（实例变量）或者相同方法（实例方法）时，如果需要在子类中访问父类的属性或方法时，super.不能省略。
    4. this可以单独输出，super不能单独输出。
    5. super(实参); 通过子类的构造方法调用父类的构造方法，目的是为了完成父类型特征的初始化和赋值。
    6. 当一个构造方法第一行没有显示的调用“super(实参);”，也没有显示的调用“this(实参)”，系统会自动调用super()。因此一个类中的无参数构造方法建议显示的定义出来。
    7. super(实参); 这个语法只能出现在构造方法第一行。
    8. 在Java语言中只要new对象，Object的无参数构造方法一定会执行。
 */
public class SuperTest01 {
    public static void main(String[] args) {
        Student s = new Student("jack", 20, 90.0);
        s.print();
    }
}


class Person extends Object{
    String name;
    int age;

    public Person(){
        super();
        System.out.println("Person的无参数构造方法执行了");
    }
}

class Student extends Person {
    String name;
    double score;

    public Student(){
    }

    public Student(String name, int age, double score) {
        super();
        this.name = name;
        this.age = age;
        this.score = score;
    }

    public void print(){
        System.out.println(this.name); // jack
        System.out.println(super.name); // null
    }
}