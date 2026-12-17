package com.harry;

import java.util.Objects;

public class Student implements Comparable<Student> {
    public Integer age;
    public String name;

    public Student() { }
    public Student(Integer age, String name) {
        this.age = age;
        this.name = name;
    }
    public Student(String name, Integer age) {
        this.age = age;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        return Objects.equals(age, student.age) && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(age, name);
    }

    @Override
    public int compareTo(Student o) {
        return this.name.equals(o.name) ? this.age - o.age : this.name.compareTo(o.name);
    }
    @Override
    public String toString() {
        return "Student{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
