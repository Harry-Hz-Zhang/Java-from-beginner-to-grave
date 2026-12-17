package com.harry;

import java.util.Stack;

public class StackTest {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1); // 对应的 offerLast
        stack.push(1);
        stack.push(1);

        stack.peek();

        stack.pop();  // 对应的 pollLast
        stack.pop();
        stack.pop();

        while(!stack.isEmpty()) {
            var e = stack.pop();
        }
    }
}
