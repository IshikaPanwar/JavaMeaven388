package com.example;

/**
 * Binary search works only on a sorted array.
 * Each step compares the target with the middle element and eliminates half the range.
 * Time complexity: O(log n) for n elements.
 */
public class BinarySearch {

    /**
     * Returns the index of target in sortedArray, or -1 if not found.
     */
    public static int binarySearch(int[] sortedArray, int target) {
        int left = 0;
        int right = sortedArray.length - 1;

        while (left <= right) {
            // Avoid overflow: mid = (left + right) / 2 written safely
            int mid = left + (right - left) / 2;

            if (sortedArray[mid] == target) {
                return mid;
            } else if (sortedArray[mid] < target) {
                // Target is in the right half
                left = mid + 1;
            } else {
                // Target is in the left half
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] sortedNumbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;

        int index = binarySearch(sortedNumbers, target);
        if (index >= 0) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println(target + " not found in the array.");
        }
    }
}
