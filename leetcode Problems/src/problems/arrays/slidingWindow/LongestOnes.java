package problems.arrays.slidingWindow;

/**
 * #1004 - Max Consecutive Ones III
 * Approach: Sliding Window
 * Time Complexity: O(n) - We traverse the array once with two pointers.
 * Space Complexity: O(1) - Only a few integer variables are used.
 */
public class LongestOnes {
    public int longestOnes(int[] nums, int k) {
        int l = 0; // Left pointer of the window
        int zeroCount = 0; // Number of zeros currently in the window
        int best = 0; // Maximum window size found

        for (int r = 0; r < nums.length; r++) {
            // If we encounter a zero, increment the zero count
            if (nums[r] == 0) zeroCount++;

            // If zero count exceeds k, shrink the window from the left
            while (zeroCount > k) {
                if (nums[l] == 0) zeroCount--;
                l++;
            }

            // Update the maximum consecutive ones found so far
            best = Math.max(best, r - l + 1);
        }

        return best;
    }
}
