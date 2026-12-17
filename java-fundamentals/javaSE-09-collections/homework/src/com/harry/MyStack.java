package com.harry;

import java.util.Arrays;

/**
 * 基于数组实现的简单泛型栈
 */
public class MyStack<E> {
    private static final int DEFAULT_CAPACITY = 10;

    // 底层使用 Object[] 存储元素，避免 Java 不允许直接创建泛型数组的问题
    private Object[] elementData;
    private int size;

    public MyStack() {
        this(DEFAULT_CAPACITY);
    }

    public MyStack(int cap) {
        if (cap < 0) {
            throw new IllegalArgumentException("栈容量不能为负数: " + cap);
        }
        this.elementData = new Object[cap];
    }

    /**
     * 获取栈顶元素（不移除）
     */
    @SuppressWarnings("unchecked")
    public E get() {
        if (size == 0) {
            throw new IllegalStateException("栈为空，无法获取元素");
        }
        return (E) elementData[size - 1];
    }

    /**
     * 压栈：向栈顶添加元素
     */
    public boolean add(E e) {
        if (size == elementData.length) {
            int oldCapacity = elementData.length;
            // 原容量为 0 时直接扩容到默认容量；否则按 1.5 倍扩容（容量为 1 时保证至少加 1）
            int newCapacity = oldCapacity == 0
                    ? DEFAULT_CAPACITY
                    : Math.max(oldCapacity + 1, oldCapacity + (oldCapacity >> 1));
            this.elementData = Arrays.copyOf(this.elementData, newCapacity);
        }
        elementData[size++] = e;
        return true;
    }

    /**
     * 弹栈：移除栈顶元素
     */
    public boolean pop() throws Exception {
        if (size == 0) {
            throw new Exception("没有元素，无法 pop");
        }
        // 将弹出的位置置为 null，避免对象游离造成内存泄漏
        elementData[--size] = null;
        return true;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elementData, size));
    }
}
