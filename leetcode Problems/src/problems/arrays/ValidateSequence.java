package problems.arrays;

import java.util.List;
import java.util.Objects;

/**
 * Validate Subsequence
 *
 * Problem Statement:
 * Given two non-empty arrays of integers, write a function that determines whether
 * the second array is a subsequence of the first one.
 *
 * A subsequence of an array is a set of numbers that aren't necessarily adjacent
 * in the array but that are in the same order as they appear in the array.
 * For instance, the numbers [1, 3, 4] form a subsequence of the array [1, 2, 3, 4],
 * and so do the numbers [2, 4]. Note that a single number in an array and the array
 * itself are both valid subsequences of the array.
 *
 * LeetCode Link: https://leetcode.com/problems/is-subsequence/
 * (Note: The LeetCode version "Is Subsequence" usually uses strings, whereas this
 * version covers both arrays of integers and strings.)
 *
 * Example:
 * array = [5, 1, 22, 25, 6, -1, 8, 10]
 * sequence = [1, 6, -1, 10]
 * Output: true
 *
 * Logic Explanation:
 * 1. Initialize two pointers, one for the main array and one for the potential subsequence.
 * 2. While both pointers are within their respective bounds:
 *    - If the elements at the current pointers match, increment the subsequence pointer.
 *    - Always increment the main array pointer.
 * 3. After the loop, if the subsequence pointer has reached the end of the subsequence,
 *    it means all elements were found in the correct order.
 *
 * Time Complexity: O(n) - where n is the length of the main array.
 * Space Complexity: O(1).
 */
public class ValidateSequence {
    public static boolean isValidSubsequence(List<Integer> array, List<Integer> sequence) {
        int arrayIndex = 0, seqIndex = 0;
        while (arrayIndex < array.size() && seqIndex < sequence.size()){
            if (Objects.equals(array.get(arrayIndex), sequence.get(seqIndex))) {
                seqIndex++;
            }
            arrayIndex++;
        }
        return seqIndex == sequence.size();
    }

    public boolean isSubsequence(String s, String t) {
        int arrayIndex = 0, seqIndex = 0;
        while (arrayIndex < t.length() && seqIndex < s.length()){
            if (t.charAt(arrayIndex) == s.charAt(seqIndex)){
                seqIndex++;
            }
            arrayIndex++;
        }
        return seqIndex == s.length();
    }
}
