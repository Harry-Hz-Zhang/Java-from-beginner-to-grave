// 系统给静态变量赋默认值：
// 系统给静态变量初始化：  classload

// 静态变量根据 JVM 规范，应该存储在方法区中
// 实现中，放在 heap 中
// 存储在堆内存的 Class 对象内部

// Class 对象是什么？ -> 放在 heap 中
//  类名.class 就是一个 Class 对象
// 一个类就会对应一个 class 对象

public class StaticTest02 {
    public static void main(String[] args) {
        System.out.println("中国人的国籍：" + Chinese.country);

        Chinese c1 = new Chinese("zhangsan");
    }
}

class Chinese {
    public String name;

    // 关于静态变量什么时候初始化？什么时候赋默认值？
    public static String country = "中国";  // 类加载时候注入的

    public Chinese() {}
    public Chinese(String name) {
        this.name = name;
    }
}

/*

关于实例变量的赋值和初始化，是在创建对象、构造代码块以及构造方法体中执行的。
关于静态变量的赋值和初始化，是在类加载器加载的时候进行的。

*/