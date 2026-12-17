package com.harry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/*
    集合的通用遍历方式：
        第一步：获取集合依赖的迭代器对象。
        第二步：通过迭代器对象中的两个方法来完成遍历。
*/
public class CollectionTest02 {
    public static void main(String[] args) {
        // 创建集合
        Collection<String> names = new ArrayList<>();
        // 添加元素
        names.add("张三");
        names.add("李四");
        names.add("王五");
        names.add("赵六");
        names.add("熊大");

        // 迭代集合中的元素。
        // 第一步：获取集合依赖的迭代器对象
        Iterator<String> it = names.iterator();
        // 这里就是 hasNext 和 next 交替执行实现集合的遍历
        while(it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }

        // 同时还可以使用 for each
        // foreach 可以用于数组，也可以用于 集合的遍历
        for (String s : names) {
            System.out.println(s);
        }

        // 也可以是如下的这种方式
        for (Iterator<String> i = names.iterator(); i.hasNext(); ) {
            String name = i.next();
            System.out.println(name);
        }
    }
}
