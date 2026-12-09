public class User implements Cloneable {
    @Override
    public Object clone() throws CloneNotSupportedException {  // 编译时异常
        return super.clone();
    }

    public Object test() throws RuntimeException {  // 编译时异常
        return null;
    }
}