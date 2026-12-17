package com.harry;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetTest01 {
    public static void main(String[] args) {
        TreeSet<User> s = new TreeSet<>(new Comparator<User>() {
            @Override
            public int compare(User o1, User o2) {
                return o1.age.compareTo(o2.age);
            }
        });
        s.add(new User("harry", 12));
        s.add(new User("hz", 14));
        s.add(new User("Hz", 21));
        s.add(new User("h", 13));
        s.add(new User("张三", 41));

        for (var e : s) {
            System.out.println(e);
        }
    }
}
