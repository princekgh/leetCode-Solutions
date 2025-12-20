package problems.arrays;

/**
 * Sorted Squared Array
 *
 * Problem Statement:
 * Write a function that takes in a non-empty array of integers that are sorted
 * in ascending order and returns a new array of the same length with the squares
 * of the original integers also sorted in ascending order.
 *
 * LeetCode Link: https://leetcode.com/problems/squares-of-a-sorted-array/
 *
 * Example:
 * array = [-4, -1, 0, 3, 10]
 * Output: [0, 1, 9, 16, 100]
 *
 * Logic Explanation:
 * 1. Since the input array is sorted, the largest squares will come from either
 *    the smallest (most negative) or the largest (most positive) numbers.
 * 2. Use two pointers: 'left' at the start and 'right' at the end of the array.
 * 3. Create a result array of the same length.
 * 4. Fill the result array from back to front (from largest to smallest square):
 *    - Compare the absolute values of the elements at the left and right pointers.
 *    - Square the larger absolute value and place it in the current position of the result array.
 *    - Move the corresponding pointer (left forward or right backward).
 * 5. Return the result array.
 *
 * Time Complexity: O(n) - where n is the length of the input array.
 * Space Complexity: O(n) - for the result array.
 */
public class SortedSquaredArray {
    public int[] sortedSquaredArray(int[] array) {
        int n = array.length;
        int[] result = new int[n];
        int left = 0, right = n - 1;
        int pos = n - 1;

        while (left <= right) {
            if (Math.abs(array[left]) > Math.abs(array[right])) {
                result[pos--] = array[left] * array[left];
                left++;
            } else {
                result[pos--] = array[right] * array[right];
                right--;
            }
        }

        return result;
    }
}
