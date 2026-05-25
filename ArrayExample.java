package com.example;

/**
 * Demonstrates basic array operations: creation, traversal, and finding max value.
 * Arrays store elements in contiguous memory with zero-based indexing.
 */
public class ArrayExample {

    public static void main(String[] args) {
        // Fixed-size array of integers
        int[] numbers = {10, 25, 7, 42, 18};

        System.out.println("Array elements:");
        // Classic for-loop: use index to access each element
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("  index " + i + " = " + numbers[i]);
        }

        // Enhanced for-loop (for-each): reads each value without an index
        int max = numbers[0];
        for (int value : numbers) {
            if (value > max) {
                max = value;
            }
        }
        System.out.println("Maximum value in array: " + max);
    }
}
