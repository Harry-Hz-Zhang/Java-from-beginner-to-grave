package com.harry;

public class StringTest05 {
    public static void main(String[] args) {
        String s = new String("");
        System.out.println(s.isEmpty()); // true

        String str1 = "harry";
        String str2 = new String("harry");

        System.out.println(str1.equals(str2)); // true
        System.out.println(s.equals(str1)); // false

        String str = "hello world";
        boolean flag2 = str.equalsIgnoreCase("hello WORLD");
        System.out.println(flag2);

        // 把int类中转化为字符串
        System.out.println(String.valueOf(123) + 4); // 输出："1234"

        // 把double类型转化为字符串
        System.out.println(String.valueOf(3.1415926535) + 4);

        // 把boolean类型转化为字符串
        System.out.println(String.valueOf(true) + 4); // 输出："true4"

        // 把char类型转化为字符串
        System.out.println(String.valueOf('A') + 4); // 输出："A4"

        User u = new User();
        System.out.println(String.valueOf(u));
        // 因为 valueOf 的底层其实是调用的 toString()，返回的其实就是地址
        /*
            public static String valueOf(Object obj) {
                return (obj == null) ? "null" : obj.toString();
            }
         */


        try {
            System.out.println(String.valueOf(null));
            // 这里会导致 null.length 所以 exception 了

            // 因为其实是重载的时候最后才会走 object 这个东西

        } catch (NullPointerException e) {
            e.printStackTrace();
        }


        User.m1(null);
        User.m1("adf"); // obj

        char[] chars = {1, 2, 3};
        User.m1(chars);
        User.m1(new Object()); // obj
    }
}

class User {
    public static void m1(Object obj) {
        System.out.println("obj");
    }
    public static void m1(char[] chars) {  // 这个类型更加具体
        System.out.println("chars");
    }
}
