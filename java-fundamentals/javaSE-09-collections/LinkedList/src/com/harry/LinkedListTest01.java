package com.harry;

import java.util.Deque;
import java.util.LinkedList;

/**
 *  boolean offerFirst(E e);	在双链表开头插入元素，并返回是否插入成功
 *  boolean offerLast(E e);	    在双链表末尾插入元素，并返回是否插入成功
 *  E pollFirst();	            删除双链表开头的元素，如果没有元素则返回null
 *  E pollLast();	            删除双链表末尾的元素，如果没有元素则返回null
 *  E peekFirst();	            获取双链表开头的元素，如果没有元素则返回null
 *  E peekLast();	            获取双链表末尾的元素，如果没有元素则返回null
 */

public class LinkedListTest01 {
    public static void main(String[] args) {

        // LinkedList 也可以模拟 queue，因为实现了 deque 中的接口方法，实现 fifo 效果
        Deque<Integer> dq = new LinkedList<>();

        // 入队(从队尾入队)
//        dq.offer(1);
//        dq.offer(2);
//        dq.offer(3);
//        dq.offer(4);
//        dq.offer(5);

        // 显示指定从队尾入队
        dq.offerLast(1);
        dq.offerLast(2);
        dq.offerLast(3);
        dq.offerLast(4);
        dq.offerLast(5);

        // 查看队首元素 / 队尾元素
        System.out.println(dq.peekFirst());
        System.out.println(dq.peekLast());

        // 出队(从队首出队)
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollFirst());
        System.out.println(dq.pollFirst());


    }
}
