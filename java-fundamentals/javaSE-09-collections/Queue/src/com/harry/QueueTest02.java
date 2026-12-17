package com.harry;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

/**
 * 队列的实现方式其实是 2 种
 *  顺序队列 -> 没有这样实现的
 *  循环队列 -> ArrayDeque
 *             ArrayDeque 的性能要优于 LinkedList
 */
public class QueueTest02 {
    public static void main(String[] args) {
        // 创建双端队列
        Deque<Integer> deque = new ArrayDeque<>();

        // 队头进
        deque.offerFirst(1);
        deque.offerFirst(2);
        deque.offerFirst(3);
        deque.offerFirst(4);

        // 队尾出
        System.out.println(deque.pollLast());
        System.out.println(deque.pollLast());
        System.out.println(deque.pollLast());
        System.out.println(deque.pollLast());

        // 队尾进
        deque.offerLast(1);
        deque.offerLast(2);
        deque.offerLast(3);
        deque.offerLast(4);

        // 队头出
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollFirst());
        System.out.println(deque.pollFirst());
    }
}

// Java中提供了一个Stack类，可以用于表示栈。另外栈相关方法Deque中也有，
// 也就是说 LinkedList、ArrayDeque 都能实现栈的特点：
/*
        void push(E e);	    入栈操作，在栈顶添加元素，如果栈满了，会抛出异常
        E pop();	        出栈操作，返回栈顶的元素并删除，如果栈为空，则抛出异常
        E peek();	        获得栈顶元素，但不删除栈顶元素，如果栈为空，返回null
        boolean isEmpty();	判断栈是否为空，如果为空则返回true；否则返回false
 */

class Test01 {
    public static void main(String[] args) {
        // 创建LinkedList集合，用于实现栈
        Deque<Integer> stack = new LinkedList<>();

        // 入栈操作，在栈顶添加元素
        stack.push(111);
        stack.push(222);
        stack.push(333);
        stack.push(444);
        // 遍历栈中的所有元素，直到栈为空为止
        while(!stack.isEmpty()) {
            // 出栈操作，获取栈顶元素
            System.out.println(stack.pop());
        }
    }
}