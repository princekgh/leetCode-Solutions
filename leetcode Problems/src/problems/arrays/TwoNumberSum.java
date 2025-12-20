package problems.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Two Number Sum
 *
 * Problem Statement:
 * Write a function that takes in a non-empty array of distinct integers and an
 * integer representing a target sum. If any two numbers in the input array sum
 * up to the target sum, the function should return them in an array, in any order.
 * If no two numbers sum up to the target sum, the function should return an empty array.
 *
 * LeetCode Link: https://leetcode.com/problems/two-sum/
 * (Note: The LeetCode version "Two Sum" usually returns the indices of the numbers,
 * whereas this version returns the values themselves.)
 *
 * Example:
 * array = [3, 5, -4, 8, 11, 1, -1, 6]
 * targetSum = 10
 * Output: [-1, 11]
 *
 * Logic Explanation (Hash Map for complements):
 * 1. Initialize a hash map to store numbers we have seen so far.
 * 2. Iterate through each number in the array:
 *    - Calculate the complement = targetSum - number.
 *    - If the complement is already in the hash map, return [number, complement].
 *    - Otherwise, add the current number to the hash map.
 * 3. If the loop finishes without finding a pair, return an empty array.
 *
 * Time Complexity: O(n) - where n is the length of the input array.
 * Space Complexity: O(n) - to store numbers in the hash map.
 */
public class TwoNumberSum {
    /**
     * Returns two values that sum to target, or an empty array if none.
     */
    public int[] twoNumbers(int[] nums, int target){
        Map<Integer, Boolean> map = new HashMap<>();
        for(int num: nums){
            int complement = target - num;
            if(map.containsKey(complement)){
                return new int[]{num, complement};
            }
            map.put(num, true);
        }
        return new int[]{};
    }
}
