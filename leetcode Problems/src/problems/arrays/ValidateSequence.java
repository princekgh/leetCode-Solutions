package problems.arrays;

import java.util.List;
import java.util.Objects;

/**
 * Validate Subsequence (Array/List) and String variant.
 * Time: O(n), Space: O(1).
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
