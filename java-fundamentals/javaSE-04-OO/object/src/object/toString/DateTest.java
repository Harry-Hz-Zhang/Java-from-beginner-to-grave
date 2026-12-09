package object.toString;

import object.Date;

/*
    public String toString() {
        return getClass().getName() + "@" + Integer.toHexString(hashCode());
    }

    1. this.getClass().getName() 获取是全限定类名
    2. @ 符号
    3. Integer.toHexString(this.hashCode()) 将 this.hashCode() 方法返回的值是十进制的整数，Integer.toHexString()方法可以将十进制转换成十六进制。
    4. 默认情况下Object类的toString()方法是怎么实现的？
       全限定类名 + @ + 十六进制的数字。
       可以等同看做一个java对象的内存地址。

    5. Object类设计toString()方法是干啥的？
       将java对象转换成字符串的表示形式。
 */

public class DateTest {
    public static void main(String[] args) {
        Date date = new Date(2008, 8, 8);
        String s = date.toString();
        System.out.println(s); // object.toString.Date@2f4d3709

        System.out.println(date);
    }
}
