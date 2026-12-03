public class Bird extends Animal {

    @Override
    public void move() {
        System.out.println("Bird fly");
    }

    // 子类独有的方法
    public void sing() {
        System.out.println("鸟儿在唱歌！");
    }
}
