package com.harry;

import java.util.LinkedHashSet;

public class LinkedHashSetTest01 {
    public static void main(String[] args) {
        LinkedHashSet<User> s = new LinkedHashSet<>();
        s.addLast(new User("harry", 12));
        s.addLast(new User("hz", 14));
        s.addLast(new User("Hz", 21));
        s.addLast(new User("h", 13));
        s.addLast(new User("张三", 41));

        for (var e : s) {
            System.out.println(e);
        }
    }
}
