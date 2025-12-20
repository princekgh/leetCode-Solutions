package problems.arrays;

import java.util.Arrays;

/**
 * Smallest Difference
 *
 * Problem:
 * Write a function that takes in two non-empty arrays of integers, finds the
 * pair of numbers (one from each array) whose absolute difference is closest to zero,
 * and returns an array containing these two numbers, with the number from the first
 * array in the first position.
 *
 * Approach:
 * 1. Sort both arrays.
 * 2. Use two pointers to iterate through the arrays.
 * 3. Calculate the absolute difference between the numbers at the current pointers.
 * 4. Update the smallest difference and the result pair if a smaller difference is found.
 * 5. Move the pointer of the array with the smaller number forward to potentially find a smaller difference.
 * 6. If the difference is zero, return the pair immediately.
 *
 * Complexity:
 * Time: O(n log n + m log m) where n is the length of arrayOne and m is the length of arrayTwo.
 * Space: O(1) beyond the space used for sorting (depending on the sorting algorithm).
 *
 * LeetCode LCCI 16.06: https://leetcode.cn/problems/smallest-difference-lcci/ (Similar)
 */
public class SmallestDifference {
    public static int[] smallestDifference(int[] arrayOne, int[] arrayTwo) {
        Arrays.sort(arrayOne);
        Arrays.sort(arrayTwo);
        int idxOne = 0;
        int idxTwo = 0;
        long smallestDiff = Long.MAX_VALUE;
        long currentDiff;
        int[] smallestPair = new int[2];

        while (idxOne < arrayOne.length && idxTwo < arrayTwo.length) {
            long firstNum = arrayOne[idxOne];
            long secondNum = arrayTwo[idxTwo];

            if (firstNum < secondNum) {
                currentDiff = secondNum - firstNum;
                idxOne++;
            } else if (secondNum < firstNum) {
                currentDiff = firstNum - secondNum;
                idxTwo++;
            } else {
                return new int[] {(int) firstNum, (int) secondNum};
            }

            if (smallestDiff > currentDiff) {
                smallestDiff = currentDiff;
                smallestPair = new int[] {(int) firstNum, (int) secondNum};
            }
        }
        return smallestPair;
    }
}
