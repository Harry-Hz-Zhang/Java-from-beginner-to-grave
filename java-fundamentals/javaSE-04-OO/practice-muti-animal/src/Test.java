public class Test {
    public static void main(String[] args) {
        // 用 Animal 类型的数组保存不同子类的对象。
        Animal[] animals = {
                new Dog("Buddy", 3),
                new Cat("Luna", 2),
                new Bird("Tweety", 1),
                new Bird2("Polly", 4)
        };

        for (Animal animal : animals) {
            // 运行时根据对象的实际类型调用对应的方法。
            animal.display();
            animal.eat();

            // 飞行和说话是独立的能力，同一个对象可以同时具备两种能力。
            if (animal instanceof Flyable flyable) {
                flyable.fly();
            }
            if (animal instanceof Speakable speakable) {
                speakable.speak();
            }
        }
    }
}
