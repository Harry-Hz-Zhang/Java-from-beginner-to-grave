public class Dog extends Animal{
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void display() {
        System.out.println("Dog is displaying");
    }

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
}
