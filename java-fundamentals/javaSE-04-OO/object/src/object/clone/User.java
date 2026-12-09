package object.clone;

public class User implements Cloneable{  // 这是一个「标记性接口」，只有实现这个接口才可以去 clone
    //  Cloneable 这里面一个 func 都没，标记这个class 的对象是可以被 clone 的
    // JVM 认为是可以 clone 的
    public int id;
    public User(int id) {
        this.id = id;
    }

    @Override
    protected Object clone () throws CloneNotSupportedException {
        return super.clone();
    }
}
