package tests;

import problems.arrays.ValidateSequence;

import java.util.Arrays;
import java.util.List;

public class TestValidateSequence {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(5, 1, 22, 25, 6, -1, 8, 10);
        List<Integer> seq1 = Arrays.asList(1, 6, -1, 10);
        List<Integer> seq2 = Arrays.asList(5, 25, 8, 10, 11);

        TestUtils.assertTrue(ValidateSequence.isValidSubsequence(arr, seq1), "validateSubsequence true case");
        TestUtils.assertFalse(ValidateSequence.isValidSubsequence(arr, seq2), "validateSubsequence false case");

        ValidateSequence vs = new ValidateSequence();
        TestUtils.assertTrue(vs.isSubsequence("abc", "ahbgdc"), "isSubsequence string true");
        TestUtils.assertFalse(vs.isSubsequence("axc", "ahbgdc"), "isSubsequence string false");

        System.out.println("TestValidateSequence: OK");
    }
}
