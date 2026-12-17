package com.harry;

import java.util.Objects;

/*
    HashMap集合是如何保证key不可重复的?
        需要同时重写 hashCode + equals 方法。
        equals为true的情况下，hashCode值必须是一样的。
        equals为true的前提下，hashCode值不同的话，可能会导致key重复添加。
*/
public class User {
    private String name;
    private int age;

    public User() { }
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // hashCode + equals
    // 重写两个方法
    // 业务场景要求 => 当 name 和 age 都是相等的时候就表示同一个 User

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof User user)) return false;
        return age == user.age && Objects.equals(name, user.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
