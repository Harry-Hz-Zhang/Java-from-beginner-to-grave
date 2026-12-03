public class EagerSingleton {
    private static EagerSingleton instance = new EagerSingleton();
    private EagerSingleton() {}  // 将构造方法设为私有化
    public static EagerSingleton getInstance() {  // 提供一个公有的静态方法，以获取实例
        return instance;
    }
}
