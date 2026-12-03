public abstract class Animal {
    public String name;
    public int age;

    Animal() {}
    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract public void display();
    abstract public void eat();
}
