/*

    什么时候考虑将类定义为抽象类？
      如果类中有些方法无法实现或者没有意义，可以将方法定义为抽象方法。
      类定义为抽象类。这样在抽象类中只提供公共代码，具体的实现强行交给子类去做。
      比如一个 Person 类有一个问候的方法 greet()，但是不同国家的人问候的方式不同，因此 greet() 方法具体实现应该交给子类。
      再比如主人喂养宠物的例子中的宠物Pet，Pet中的 eat() 方法的方法体就是没有意义的。

    abstract 关键字不能和 private，final，static 关键字共存。
 */

public abstract class Person {

    // 抽象类中可以有抽象的内容，也可以有非抽象的内容。
    private String name;

    public Person(){}

    // 抽象类有构造方法，但是抽象类无法实例化。这个构造方法是给子类使用的。
    // 因为子类创建的时候要调用：super(...)
    public Person(String name) {
        this.name = name;
    }

    // 非抽象方法
    public String getName() {
        return name;
    }
    // 非抽象方法
    public void setName(String name) {
        this.name = name;
    }

    // 抽象方法
    public abstract void greet();
}


abstract class Person_ {

    // 抽象类中可以有抽象的内容，也可以有非抽象的内容。
    private String name;

    public Person_() {}
    public Person_(String name) {}

    // 非抽象方法
    public String getName() {
        return name;
    }
    // 非抽象方法
    public void setName(String name) {
        this.name = name;
    }

    // 抽象方法
    public void greet() { };
}
