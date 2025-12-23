package tests;

import problems.arrays.slidingWindow.LongestRepeatingCharacterReplacement;

public class TestLongestRepeatingCharacterReplacement {
    public static void main(String[] args) {
        LongestRepeatingCharacterReplacement solver = new LongestRepeatingCharacterReplacement();

        // Example 1
        String s1 = "ABAB";
        int k1 = 2;
        int expected1 = 4;
        int actual1 = solver.characterReplacement(s1, k1);
        TestUtils.assertEquals(expected1, actual1, "Example 1");

        // Example 2
        String s2 = "AABABBA";
        int k2 = 1;
        int expected2 = 4;
        int actual2 = solver.characterReplacement(s2, k2);
        TestUtils.assertEquals(expected2, actual2, "Example 2");

        // Edge case: empty string
        String s3 = "";
        int k3 = 1;
        int expected3 = 0;
        int actual3 = solver.characterReplacement(s3, k3);
        TestUtils.assertEquals(expected3, actual3, "Empty string case");

        // Edge case: k = 0
        String s4 = "AAABBC";
        int k4 = 0;
        int expected4 = 3;
        int actual4 = solver.characterReplacement(s4, k4);
        TestUtils.assertEquals(expected4, actual4, "k=0 case");

        System.out.println("TestLongestRepeatingCharacterReplacement: OK");
    }
}
