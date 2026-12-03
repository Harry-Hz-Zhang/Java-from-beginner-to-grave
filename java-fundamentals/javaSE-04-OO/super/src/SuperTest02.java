public class SuperTest02 {
    public static void main(String[] args) {
        Worker w = new Teacher();
        w.doSome();
    }
}

class Worker {
    public void doSome(){
        System.out.println("do some....");
    }
}

class Teacher extends Worker {
    // 要求重写doSome()方法，但是要求在父类doSome方法代码的基础之上进行功能扩展。
    @Override
    public void doSome() {
        // 前扩展
        System.out.println("前面的扩展代码");
        // 把父类中的方法执行一下
        super.doSome();
        // 后扩展
        // 然后再基于这个代码进行功能扩展。
        System.out.println("后面的扩展代码");
    }
}