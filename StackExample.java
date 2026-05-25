package com.example;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Stack follows Last-In-First-Out (LIFO): the last element pushed is popped first.
 * {@link Deque} is used here as a stack implementation.
 */
public class StackExample {

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        // push adds to the top of the stack
        stack.push(100);
        stack.push(200);
        stack.push(300);

        // peek views the top without removing it
        System.out.println("Top of stack (peek): " + stack.peek());
        // pop removes and returns the top element
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Remaining top: " + stack.peek());
    }
}
