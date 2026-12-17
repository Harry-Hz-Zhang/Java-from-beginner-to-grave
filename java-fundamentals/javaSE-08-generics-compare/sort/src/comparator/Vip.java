package comparator;

public class Vip {
    private String name;
    private int age;

    public Vip(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Vip{name='" + name + "', age=" + age + "}";
    }
}
