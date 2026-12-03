/*
    1. 抽象类如何定义？
      a. abstract class 类名{}
    2. 抽象类有构造方法，但无法实例化。抽象类的构造方法是给子类使用的。
    3. 抽象方法如何定义？
      a. abstract 方法返回值类型 方法名(形参);
    4. 抽象类中不一定有抽象方法，但如果有抽象方法那么类要求必须是抽象类。
    5. 一个非抽象的类继承抽象类，要求必须将抽象方法进行实现/重写。
 */

public class AbstractTest01 {
    public static void main(String[] args) {
        // 抽象类无法创建对象。
//        Person p1 = new Person();
        // Person p2 = new Person("lucy");

        Person p1 = new EnglishPerson("lucy");
        p1.greet();

        Person p2 = new ChinesePerson("杰克");
        p2.greet();
    }
}
