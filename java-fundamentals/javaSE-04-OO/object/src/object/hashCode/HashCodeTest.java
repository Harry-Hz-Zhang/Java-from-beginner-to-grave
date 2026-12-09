package object.hashCode;

/*
    1. 对于“目前”来说，Object 类中的 hashCode() 方法我们是不需要重写的。
    2. Object 类中是如何实现 hashCode 方法的？
        public native int hashCode();
        native 修饰了，因此这个方法底层调用的是 C++。

    3. 设计 hashCode() 方法的目的是什么？
        调用任何一个 Java 对象的 hashCode() 方法，都会返回一个哈希值/散列值/哈希码。
        哈希值/散列值/哈希码是用在 HashMap、Hashtable 等集合类当中的。

    4. Object 对 hashCode() 方法默认的实现是怎样的？
        是通过对象的内存地址计算出来的。这是默认的实现。
 */
public class HashCodeTest {
    public static void main(String[] args) {
        Object obj1 = new Object();
        Object obj2 = new Object();

        System.out.println(obj1.hashCode());
        System.out.println(obj2.hashCode());

        // Integer 中的静态方法，输入 int 输出 16进制 的字符串
        System.out.println(Integer.toHexString(obj1.hashCode()));
    }
}
