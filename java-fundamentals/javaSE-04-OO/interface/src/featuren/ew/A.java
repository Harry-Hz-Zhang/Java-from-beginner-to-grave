package featuren.ew;

/*
    接口中的所有元素都是 public
 */
interface A {
    void m1();
    void m2();
    void m3();

    // 默认方法必须实现
    // default void m4();  // 报错
    default void defaultMethod() {
        System.out.println("default method");
    }
    default void defaultMethod2() {
        System.out.println("default method2");
        this.privateMethod();
        // 接口本身也会有一个具体的 .class 对象
        // 这里的 this 就是这个这个对象本身
        // 默认方法本质上属于实例方法
        privateMethod2();
    }
    // interface 中的私有方法本质上是服务于默认方法的
    private void privateMethod() {  // 如果不加入 private 就是错误的
        System.out.println("private method");
    }
    private static void privateMethod2() {  // 私有的静态方法也是允许的
        System.out.println("private method2");
    }

    static void staticMethod() {
        System.out.println("static method");
    }
}
