public class Cat extends Animal {

    @Override
    public void move() {
        System.out.println("猫在走猫步！");
    }

    // 子类独有的方法
    public void catchMouse() {
        System.out.println("猫抓老鼠！");
    }
}
