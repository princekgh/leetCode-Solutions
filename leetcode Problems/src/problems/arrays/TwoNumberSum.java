package problems.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum (returns the pair of values)
 * Ref: https://leetcode.com/problems/two-sum/
 *
 * Approach (Hash Map for complements):
 * - Iterate the array once.
 * - For each number num, compute complement = target - num.
 * - If complement has been seen, we found a valid pair and return it.
 * - Otherwise, record num as seen.
 *
 * Complexity:
 * - Time: O(n)
 * - Space: O(n)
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
