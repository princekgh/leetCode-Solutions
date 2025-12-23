package tests;

import problems.arrays.slidingWindow.LengthOfLongestSubstring;

public class TestLengthOfLongestSubstring {
    public static void main(String[] args) {
        LengthOfLongestSubstring solver = new LengthOfLongestSubstring();

        // Example 1
        String s1 = "abcabcbb";
        int expected1 = 3;
        int actual1 = solver.lengthOfLongestSubstring(s1);
        TestUtils.assertEquals(expected1, actual1, "Example 1: abcabcbb");

        // Example 2
        String s2 = "bbbbb";
        int expected2 = 1;
        int actual2 = solver.lengthOfLongestSubstring(s2);
        TestUtils.assertEquals(expected2, actual2, "Example 2: bbbbb");

        // Example 3
        String s3 = "pwwkew";
        int expected3 = 3;
        int actual3 = solver.lengthOfLongestSubstring(s3);
        TestUtils.assertEquals(expected3, actual3, "Example 3: pwwkew");

        // Edge case: Empty string
        String s4 = "";
        int expected4 = 0;
        int actual4 = solver.lengthOfLongestSubstring(s4);
        TestUtils.assertEquals(expected4, actual4, "Empty string");

        // Edge case: Space and symbols
        String s5 = "a b!@#a";
        int expected5 = 6; // " b!@#a" or "a b!@#" -> wait, 'a b!@#' is 6, ' b!@#a' is 6
        int actual5 = solver.lengthOfLongestSubstring(s5);
        TestUtils.assertEquals(expected5, actual5, "Space and symbols");

        System.out.println("TestLengthOfLongestSubstring: OK");
    }
}
