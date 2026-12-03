public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public void display() {
        System.out.println("Cat is displaying");
    }

    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }
}
