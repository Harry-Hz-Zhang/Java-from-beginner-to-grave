public class ChinesePerson extends Person {
    public ChinesePerson(String name) {
        super(name);
    }

    @Override
    public void greet() {
        System.out.println("你好，我的名字叫" + this.getName());
    }
}
