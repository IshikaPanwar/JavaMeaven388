package com.example;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Queue follows First-In-First-Out (FIFO): the first element added is removed first.
 * offer adds at the rear; poll removes from the front.
 */
public class QueueExample {

    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();

        // offer enqueues at the rear
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");

        // peek views the front without removing
        System.out.println("Front of queue (peek): " + queue.peek());
        // poll dequeues from the front
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Next in line: " + queue.peek());
    }
}
