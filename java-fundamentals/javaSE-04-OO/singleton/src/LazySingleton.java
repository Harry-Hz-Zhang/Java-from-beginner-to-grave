public class LazySingleton {
    private static LazySingleton instance = null;  // 声明一个静态的、私有的该类类型的变量，用于存储该类的实例
    private LazySingleton() {}  // 将构造方法设为私有化
    public static LazySingleton getInstance() {   // 提供一个公有的静态方法，以获取实例
        if (instance == null) {   // 第一次调用该方法时，才真正创建实例
            instance = new LazySingleton();
        }
        return instance;
    }
}
