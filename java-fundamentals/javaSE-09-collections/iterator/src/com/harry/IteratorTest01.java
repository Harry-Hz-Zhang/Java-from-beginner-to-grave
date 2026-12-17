package com.harry;

import java.rmi.UnexpectedException;
import java.sql.Array;
import java.util.*;

/**
 * 集合迭代过程中的异常：
 *      迭代器遍历过程中，如果使用迭代器的 remove()方法不会出现异常，但迭代过程中使用集合自身的 remove()方法时会出现并发修改异常。
 *
 * ConcurrentModificationException 并发修改异常
 *
 * 删除集合中元素的两个方法：
 *      第一：通过迭代器的 remove() 方法去删除
 *      第二：通过集合自带的 remove() 方法删除
 */
public class IteratorTest01 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        list.add("4");
        list.add("5");
        list.add("6");

        Iterator<String> it = list.iterator();

        /**
         * 为什么要有 fail-fast 机制？跟 🔒锁 没有关系
         *  防止数据不一致
         *  想象一下，如果没有这个异常，当你在用迭代器遍历一个 ArrayList 时，另一个地方直接用 list.remove(element) 删除了一个元素，会发生什么？
         *
         *  迭代器在遍历时，内部会维护一个“游标”（cursor）来指向下一个元素。假设你正在遍历 ["A", "B", "C"]：
         *
         *      迭代器内部认为下一个要访问的元素是 "B"（索引1）。
         *      此时，你通过 list.remove("A") 删除了 "A"。集合为了保持紧凑，会将 "B" 和 "C" 前移，数组变为 ["B", "C"]。
         *      当迭代器下一次调用 next() 时，它仍然去访问索引1的位置，结果拿到的是 "C"。
         *      "B" 就这样被跳过了！ 这就是数据不一致和不可预知的行为。
         */
        while (it.hasNext()) {
            String s = it.next();  // 其实是这一行出现的报错

            /**
             *         public E next() {
             *             checkForComodification();   // 这一行会检查版本号
             *             if (!hasNext())
             *                 throw new NoSuchElementException();
             *
             *             lastReturned = next;
             *             next = next.next;
             *             nextIndex++;
             *             return lastReturned.item;
             *         }
             */

            if ("1".equals(s)) {
                // it.remove();  // 使用迭代器自身的方式去删除
                list.remove(s);

                // 这里会爆出来异常，是一种 fail-fast 机制，为了并发的安全
                // 防止数据的不一致
            }
            System.out.println(s);
        }

        /**
         *  但是迭代器是怎么知道 集合调用了自己的 remove 方法呢？
         *  使用了什么样的机制？
         *
         *      其实就是乐观锁 modCount
         *
         *      生成一个迭代器Itr 的时候会记录当前集合的版本号，然后就是经典的乐观锁了
         *
         *      迭代器内部的 remove 方法，会再赋值乐观锁的版本号，所以没有问题
         */

        System.out.println(list);
    }
}
