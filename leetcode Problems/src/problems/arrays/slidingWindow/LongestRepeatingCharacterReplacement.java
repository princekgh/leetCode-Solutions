package problems.arrays.slidingWindow;

public class LongestRepeatingCharacterReplacement {
    /**
     * Finds the length of the longest substring containing the same letter after replacing at most k characters.
     * Approach: Sliding Window
     * Time Complexity: O(n) - Single pass through the string
     * Space Complexity: O(1) - Fixed size array (26) for character counts
     *
     * @param s The input string
     * @param k The maximum number of replacements allowed
     * @return The length of the longest valid substring
     */
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int l = 0, longest = 0, maxCount = 0;
        for (int r = 0; r < s.length(); r++) {
            // Increment count for the current character and update maxCount in the current window
            maxCount = Math.max(maxCount, ++counts[s.charAt(r) - 'A']);

            // If the number of characters to replace (window size - max frequency) exceeds k, shrink the window
            while ((r - l + 1) - maxCount > k) {
                counts[s.charAt(l) - 'A']--;
                l++;
            }

            // Update the longest valid window found so far
            longest = Math.max(longest, r - l + 1);
        }
        return longest;
    }
}
