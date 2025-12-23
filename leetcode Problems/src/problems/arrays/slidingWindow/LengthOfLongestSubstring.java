package problems.arrays.slidingWindow;

import java.util.HashSet;

/**
 * #3 - Longest Substring Without Repeating Characters
 * Approach: Sliding Window with HashSet
 * Time Complexity: O(n) - Each character is visited at most twice (once by 'r' and once by 'l').
 * Space Complexity: O(min(m, n)) - Set size is bounded by the string length 'n' and the charset size 'm'.
 */
public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int maxLength = 0, l = 0;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            // If the character is already in the set, shrink the window from the left
            while (set.contains(c)) {
                set.remove(s.charAt(l++));
            }
            set.add(c); // Add current character to the window
            // Update the maximum length found
            maxLength = Math.max(maxLength, r - l + 1);
        }
        return maxLength;
    }
}
