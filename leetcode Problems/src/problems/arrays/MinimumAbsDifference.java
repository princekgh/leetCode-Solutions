package problems.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 1200. Minimum Absolute Difference
 *
 * Problem:
 * Given an array of distinct integers arr, find all pairs of elements with the minimum absolute difference of any two elements.
 * Return a list of pairs in ascending order (with respect to pairs), each pair [a, b] follows:
 * - a, b are from arr
 * - a < b
 * - b - a equals to the minimum absolute difference of any two elements in arr
 * https://leetcode.com/problems/minimum-absolute-difference/
 *
 * Approach:
 * 1. Sort the array. Sorting helps in finding the minimum absolute difference by comparing adjacent elements.
 * 2. Iterate through the sorted array to find the minimum absolute difference between any two adjacent elements.
 * 3. Iterate through the sorted array again (or during the first pass with some optimization) to collect all pairs that have the minimum absolute difference.
 *
 * Complexity:
 * Time: O(n log n) for sorting, where n is the number of elements in arr. The subsequent pass is O(n).
 * Space: O(log n) to O(n) depending on the sorting implementation, plus O(k) for the output list where k is the number of pairs.
 */
public class MinimumAbsDifference {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;
        List<List<Integer>> result = new ArrayList<>();

        // Find the minimum absolute difference
        for (int i = 0; i < arr.length - 1; i++) {
            int diff = arr[i + 1] - arr[i];
            if (diff < minDiff) {
                minDiff = diff;
                result.clear();
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            } else if (diff == minDiff) {
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }

        return result;
    }
}
