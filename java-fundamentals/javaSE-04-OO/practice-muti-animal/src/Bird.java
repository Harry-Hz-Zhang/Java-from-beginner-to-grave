public class Bird extends Animal implements Flyable{
    public Bird(String name, int age) {
        super(name, age);
    }
    @Override
    public void fly() {
        System.out.println("Bird is flying");
    }
    @Override
    public void display() {
        System.out.println("Bird is displaying");
    }
    @Override
    public void eat() {
        System.out.println("Bird is eating");
    }
}

class Bird2 extends Bird implements Speakable{
    public Bird2(String name, int age) {
        super(name, age);
    }
    @Override
    public void fly() {
        System.out.println("Bird2 is flying");
    }
    @Override
    public void display() {
        System.out.println("Bird2 is displaying");
    }
    @Override
    public void eat() {
        System.out.println("Bird2 is eating");
    }
    @Override
    public void speak() {
        System.out.println("Bird2 is speaking");
    }
}