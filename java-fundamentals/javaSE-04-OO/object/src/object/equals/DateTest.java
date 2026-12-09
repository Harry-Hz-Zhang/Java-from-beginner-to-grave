package object.equals;

import object.Date;

/*
 * 关于 java.lang.Object 类中的 equals 方法：
 *
 * 1. 方法作用：
 *    用于判断两个 Java 对象是否相等。
 *    - 返回 true：表示两个对象相等。
 *    - 返回 false：表示两个对象不相等。
 *
 * 2. Object 类中的默认实现：
 *    public boolean equals(Object obj) {
 *        return (this == obj);
 *    }
 *    说明：默认实现使用双等号（==）直接比较两个对象的内存地址是否一致。
 *         也就是栈帧中存储的地址
 */

public class DateTest {
    public static void main(String[] args) {
        Date date1 = new Date(1, 2, 3);
        Date date2 = new Date(1, 2, 3);

        System.out.println(date1 == date2);  // false
        System.out.println(date1.equals(date2));  // true
    }
}
