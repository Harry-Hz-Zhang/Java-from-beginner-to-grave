package model;

/*
 * 关于 Java 中的访问控制权限：
 *
 * 1. 四个访问控制权限修饰符（权限从大到小排列）：
 *    - public（公开的）：在任何位置都可以访问。
 *    - protected（受保护的）：在本类、同一个包中，以及不同包的子类中可以访问。
 *    - 缺省（默认，什么修饰符都不写）：在本类和同一个包中可以访问。
 *    - private（私有的）：只能在本类中访问。
 *
 * 2. 访问控制权限修饰符可以修饰哪些成分？
 *    - 外部类：只能使用 public 和缺省。
 *    - 成员变量：四个修饰符全部都可以使用。
 *    - 成员方法：四个修饰符全部都可以使用。
 *    - 局部变量：不能使用任何访问控制权限修饰符。
 */
public class User {
    private String privateVar;
    String defaultVar;
    protected String protectedVar;
    public String publicVar;
}