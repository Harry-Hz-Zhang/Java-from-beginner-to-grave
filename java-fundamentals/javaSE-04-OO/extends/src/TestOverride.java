/*
    方法覆盖：
        1.方法覆盖又叫做方法重写。英语单词：override
        2.什么情况下需要使用方法覆盖？
            当父类中的方法无法满足子类的业务需要时，子类有权利将继承过来的方法重新写一次。
        3.方法覆盖的条件是什么？
            条件1：方法覆盖发生在具有继承关系的父子类之间。
            条件2：具有相同的方法名、相同的形参列表、相同的返回值类型。
            一句话：子类写方法的时候最好和父类方法一模一样，这样就覆盖了。
        4.方法覆盖的小细节：
            1. @Override注解标注的方法会在编译阶段检查该方法是否重写了父类的方法。
            2. 访问权限不能变低，可以变高。  // 最好一样就行了
            3. 抛出异常不能变多，可以变少。  // 异常的子类
            4. 返回值类型可以是父类方法返回值类型的子类。
            5. 私有方法不能继承，所以不能覆盖。
            6. 构造方法不能继承，所以不能覆盖。
            7. 静态方法不存在方法覆盖，方法覆盖针对的是实例方法。（方法覆盖需要和多态联合起来才有意义）
            8. 方法覆盖说的实例方法，和实例变量无关。（可以写程序测试一下）
 */
public class TestOverride {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.move();

        Animal cat = new Cat();
        cat.move();
        System.out.println(cat);
    }
}

class Animal {
    public void eat() {
        System.out.println("Animal eat...");
    }

    protected void move() {
        System.out.println("动物在移动");
    }
}

class Cat extends Animal {
    protected void move() {
        System.out.println("猫在走猫步");
    }

    // 重写 toString() 方法。
    @Override
    public String toString() {
        return "猫咪";
    }
}
