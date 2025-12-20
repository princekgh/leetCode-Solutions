package problems.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Three Number Sum
 *
 * Problem Statement:
 * Write a function that takes in a non-empty array of distinct integers and an
 * integer representing a target sum. The function should find all triplets in
 * the array that sum up to the target sum and return a two-dimensional array of
 * all these triplets. The numbers in each triplet should be ordered in ascending order,
 * and the triplets themselves should be ordered in ascending order with respect to
 * the numbers they contain.
 *
 * If no three numbers sum up to the target sum, the function should return an empty array.
 *
 * LeetCode Link: https://leetcode.com/problems/3sum/
 * (Note: The LeetCode version "3Sum" usually asks for triplets that sum to 0 and may contain duplicates,
 * whereas this version takes a targetSum and assumes distinct integers.)
 * The code is added below
 * public List<List<Integer>> threeSum(int[] nums) {
 *          List<List<Integer>> res = new ArrayList<>();
 *         Arrays.sort(nums);
 *
 *         int n = nums.length;
 *
 *         for (int i = 0; i < n - 2; i++) {
 *             // Optimization: if current number > 0, no triplet can sum to 0
 *             if (nums[i] > 0) break;
 *
 *             // Skip duplicates for i
 *             if (i > 0 && nums[i] == nums[i - 1]) continue;
 *
 *             int left = i + 1, right = n - 1;
 *
 *             while (left < right) {
 *                 int sum = nums[i] + nums[left] + nums[right];
 *
 *                 if (sum == 0) {
 *                     res.add(Arrays.asList(nums[i], nums[left], nums[right]));
 *                     left++;
 *                     right--;
 *
 *                     // Skip duplicates for left
 *                     while (left < right && nums[left] == nums[left - 1]) left++;
 *                     // Skip duplicates for right
 *                     while (left < right && nums[right] == nums[right + 1]) right--;
 *
 *                 } else if (sum < 0) {
 *                     left++;
 *                 } else {
 *                     right--;
 *                 }
 *             }
 *         }
 *
 *         return res;
 *
 * Example:
 * Input: array = [12, 3, 1, 2, -6, 5, -8, 6], targetSum = 0
 * Output: [[-8, 2, 6], [-8, 3, 5], [-6, 1, 5]]
 *
 * Logic Explanation:
 * 1. Sort the input array in ascending order. This allows us to use a two-pointer approach.
 * 2. Iterate through the array with a for loop, treating the current number as the first element of a potential triplet.
 * 3. For each element at index i, set two pointers: 'left' at i + 1 and 'right' at the end of the array.
 * 4. While left < right:
 *    a. Calculate the currentSum = array[i] + array[left] + array[right].
 *    b. If currentSum == targetSum, we found a triplet. Add it to the result and move both pointers.
 *    c. If currentSum < targetSum, move the left pointer forward to increase the sum.
 *    d. If currentSum > targetSum, move the right pointer backward to decrease the sum.
 * 5. Return the list of triplets.
 *
 * Time Complexity: O(n^2) - where n is the length of the input array.
 * Space Complexity: O(n) - to store the triplets.
 */
public class ThreeNumberSum {
    /**
     * Finds all triplets in the array that sum up to the target sum.
     *
     * @param array     An array of distinct integers.
     * @param targetSum The target sum to find.
     * @return A list of triplets that sum up to the target sum.
     */
    public static List<Integer[]> threeNumberSum(int[] array, int targetSum) {
        // Write your code here.
        Arrays.sort(array);
        List<Integer[]> result = new ArrayList<>();

        for (int i = 0; i < array.length - 2; i++) {
            int left = i + 1;
            int right = array.length - 1;

            while (left < right) {
                int currentSum = array[i] + array[left] + array[right];

                if (currentSum == targetSum) {
                    result.add(new Integer[] {
                            array[i], array[left], array[right]
                    });
                    left++;
                    right--;
                } else if (currentSum < targetSum) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

}
