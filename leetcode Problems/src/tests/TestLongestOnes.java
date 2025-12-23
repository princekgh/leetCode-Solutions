package tests;

import problems.arrays.slidingWindow.LongestOnes;

public class TestLongestOnes {
    public static void main(String[] args) {
        LongestOnes solver = new LongestOnes();

        // Example 1
        int[] nums1 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k1 = 2;
        int expected1 = 6;
        int actual1 = solver.longestOnes(nums1, k1);
        TestUtils.assertEquals(expected1, actual1, "Example 1");

        // Example 2
        int[] nums2 = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k2 = 3;
        int expected2 = 10;
        int actual2 = solver.longestOnes(nums2, k2);
        TestUtils.assertEquals(expected2, actual2, "Example 2");

        // Edge case: k = 0
        int[] nums3 = {1, 1, 0, 1, 1};
        int k3 = 0;
        int expected3 = 2;
        int actual3 = solver.longestOnes(nums3, k3);
        TestUtils.assertEquals(expected3, actual3, "k=0 case");

        // Edge case: all zeros
        int[] nums4 = {0, 0, 0, 0};
        int k4 = 2;
        int expected4 = 2;
        int actual4 = solver.longestOnes(nums4, k4);
        TestUtils.assertEquals(expected4, actual4, "all zeros case");

        System.out.println("TestLongestOnes: OK");
    }
}
