package com.harry;

import java.util.Enumeration;
import java.util.Vector;

public class VectorTest {
    public static void main(String[] args) {
        // 实例化一个Vector
        Vector<String> vector = new Vector<String>();
        // 添加元素，addElement()方法和add()方法类似
        vector.addElement("java");
        vector.addElement("HTML");
        vector.addElement("JavaScript");
        vector.addElement("CSS");
        // 遍历集合, elements()方法类似于iterator()方法
        Enumeration<String> elements = vector.elements();
        while (elements.hasMoreElements()) {
            System.out.println(elements.nextElement());
        }
    }
}
