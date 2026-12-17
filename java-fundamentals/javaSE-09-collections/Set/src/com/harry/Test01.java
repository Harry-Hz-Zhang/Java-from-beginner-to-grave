package com.harry;

import java.util.HashSet;

public class Test01 {
    public static void main(String[] args) {
        // 创建HashSet集合
        HashSet<Student> set = new HashSet<>();
        // 创建Student对象
        Student stu = new Student("张三", 18);
        // 添加元素
        set.add(stu);
        set.add(new Student("李四", 21));
        System.out.println("添加元素后：" + set);
        // 修改stu对象的实例变量值，则集合中存储对象的实例变量也改变
        stu.setName("王五");

        // 问题1：请问是否删除了HashSet集合中的stu对象呢？？？
        set.remove(stu);
        System.out.println("删除元素后：" + set);

        // 问题2：添加以下Student对象是否成功？？？
        set.add(new Student("王五", 18));
        System.out.println("添加元素后：" + set);

        // 问题3：添加以下Student对象是否成功？？？
        set.add(new Student("张三", 18));
        System.out.println("添加元素后：" + set);
    }
}