package problems.arrays;

/**
 * Sorted Squares of a Sorted Array
 * Ref: https://leetcode.com/problems/squares-of-a-sorted-array/
 *
 * Two-pointer approach from both ends, fill from the back.
 * Time: O(n), Space: O(n) for result.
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
