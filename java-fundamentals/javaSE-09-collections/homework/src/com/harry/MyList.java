package com.harry;

import java.util.Objects;

/**
 * 基于单向链表实现的简单 List 集合
 */
public class MyList<E> {
    private Node<E> head;
    private int size;

    public MyList() {}

    /**
     * 向集合末尾添加元素
     */
    public void add(E data) {
        // 如果链表为空，新节点直接作为头节点
        if (head == null) {
            head = new Node<>(data, null);
        } else {
            // 找到最后一个节点，将新节点接在它后面
            Node<E> p = head;
            while (p.next != null) { p = p.next; }
            p.next = new Node<>(data, null);
        }
        size++;
    }

    /**
     * 在指定的下标位置插入数据（合法范围：0 到 size）
     */
    public void add(int index, E data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("下标越界: " + index + ", 当前长度: " + size);
        }
        if (index == 0) {
            // 头插：新节点指向原头节点，并更新 head
            head = new Node<>(data, head);
        } else {
            // 找到前驱节点，将新节点插入到前驱节点之后
            Node<E> prev = getNode(index - 1);
            prev.next = new Node<>(data, prev.next);
        }
        size++;
    }

    /**
     * 删除第一个与指定元素相等的数据
     */
    public void remove(E data) {
        if (head == null) {
            return;
        }
        // 头节点匹配时，直接让 head 指向下一个节点
        if (Objects.equals(head.data, data)) {
            head = head.next;
            size--;
            return;
        }
        // 从头节点后开始找待删除节点的前驱节点
        Node<E> prev = head;
        while (prev.next != null) {
            if (Objects.equals(prev.next.data, data)) {
                prev.next = prev.next.next;
                size--;
                return;
            }
            prev = prev.next;
        }
    }

    /**
     * 删除对应下标的数据
     */
    public void remove(int index) {
        checkIndex(index);
        if (index == 0) {
            head = head.next;
        } else {
            // 找到前驱节点，跳过待删除节点
            Node<E> prev = getNode(index - 1);
            prev.next = prev.next.next;
        }
        size--;
    }

    /**
     * 修改指定下标位置的元素，返回修改前的旧值
     */
    public E set(int index, E data) {
        checkIndex(index);
        Node<E> target = getNode(index);
        E oldData = target.data;
        target.data = data;
        return oldData;
    }

    /**
     * 获取指定下标位置的元素
     */
    public E get(int index) {
        checkIndex(index);
        return getNode(index).data;
    }

    /**
     * 查询指定元素第一次出现的下标，不存在返回 -1
     */
    public int indexOf(E data) {
        Node<E> p = head;
        int index = 0;
        while (p != null) {
            if (Objects.equals(p.data, data)) {
                return index;
            }
            p = p.next;
            index++;
        }
        return -1;
    }

    /**
     * 判断集合中是否包含指定元素
     */
    public boolean contains(E data) {
        return indexOf(data) != -1;
    }

    /**
     * 获取集合中的元素个数
     */
    public int size() {
        return size;
    }

    /**
     * 判断集合是否为空
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 清空集合中的所有元素
     */
    public void clear() {
        head = null;
        size = 0;
    }

    // 检查下标是否合法（0 到 size - 1）
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("下标越界: " + index + ", 当前长度: " + size);
        }
    }

    // 获取指定合法下标对应的节点
    private Node<E> getNode(int index) {
        Node<E> p = head;
        for (int i = 0; i < index; i++) {
            p = p.next;
        }
        return p;
    }

    // 内部类（节点类）
    // 1. 为什么要使用内部类？该节点类仅限于在 MyList 类当中使用，避免在其他地方被误用，因此定义为内部类。

    // 2. 定义为实例内部类还是静态内部类，有没有标准？优先使用静态内部类，因为它节省内存：
    //    实例（非静态）内部类的每个对象都会隐式持有一个外部类对象的引用， this
    //    节点一多，每个节点就白白多出一份引用开销，而节点本身并不需要访问 MyList 的实例成员。

    // 3. 静态内部类不能引用外部类的类型参数 E，所以让它自带一个泛型参数 E（JDK 的
    //    java.util.LinkedList.Node 也是这么写的）；外部使用时写 Node<E>，创建对象时写 new Node<>(...)。

    private static class Node<E> {
        private E data;
        private Node<E> next;
        public Node() {
            next = null;
        }
        public Node(E data, Node<E> next) {
            this.data = data;
            this.next = next;
        }
    }
}
