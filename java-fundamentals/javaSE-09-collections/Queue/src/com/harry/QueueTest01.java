package com.harry;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 首先明确队列是一种逻辑的结构
 *
 *  boolean offer(E e);	    在队列末尾添加元素，如果队列已满则返回false
 *  E element();	        查看队列头部元素，如果队列为空则抛出异常
 *  E peek();	            查看队列头部元素，如果队列为空则返回null
 *  E poll();	            删除队列头部元素，如果队列为空则返回null
 *  boolean isEmpty();	    判断队列是否为空
 */
public class QueueTest01 {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        System.out.println(q.isEmpty());
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);

        System.out.println(q.isEmpty());

        System.out.println(q.peek());

        System.out.println(q.poll());
    }
}
