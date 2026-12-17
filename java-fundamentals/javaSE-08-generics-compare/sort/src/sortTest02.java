import java.util.Arrays;

class Person implements Comparable<Person> {
    private String name;
    private int age;

    public Person() {}
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 底层调用是：p1.compareTo(p2)；p1和p2的大小。
    // = 0    p1 == p2
    // > 0    p1 > p2
    // < 0    p1 < p2
    @Override
    public int compareTo(Person o) {
        // this 和 o 的大小。
        // 编写比较规则。

        // 按照年龄升序（需要背会：this在前是升序，this在后是降序）
        //return this.age - o.age;
        //return o.age - this.age;
        return this.name.equals(o.name) ? o.age - this.age : this.name.compareTo(o.name);
    }
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

/**
 *  为什么Arrays.sort方法无法对 自定义Person 对象进行排序？
 *     1. 主要是没有指定比较/排序规则。JVM不知道怎么排序。
 *     2. 底层报错是：ClassCastException,执行了一段这样的代码：
 *         Person p = ...;
 *         Comparable c = (Comparable)p;
 *
 *         Person和Comparable没有继承关系。
 *
 *  怎么实现 数组中自定义类型Person 是可排序的？
 *     第一种方案：
 *         编写Person类的时候，让Person类实现 java.lang.Comparable 接口， 并且实现 compareTo 方法。
 *         在 compareTo 方法中编写具体的比较规则，按照名字排序？还是按照年龄排序？你自己说了算。
 *
 */
public class sortTest02 {
    public static void main(String[] args) {
        // 经过测试 Arrays.sort方法可以对: String[] Integer[] 进行排序。
        // 那么，可以对自定义类创建的对象 Person 能排序吗？
        Person p1 = new Person("back", 21);
        Person p2 = new Person("allen", 22);
        Person p3 = new Person("tom", 20);
        Person p4 = new Person("jerry", 15);

        Person[] persons = {p1, p2, p3, p4};

        // 对Person数组进行排序
        Arrays.sort(persons);

        // 遍历
        for (Person p : persons) {
            System.out.println(p);
        }
    }
}
