package tests;

import problems.arrays.SortedSquaredArray;

import java.util.Arrays;

public class TestSortedSquaredArray {
    public static void main(String[] args) {
        SortedSquaredArray ssa = new SortedSquaredArray();

        int[] out1 = ssa.sortedSquaredArray(new int[]{-4, -1, 0, 3, 10});
        TestUtils.assertArrayEquals(new int[]{0,1,9,16,100}, out1, "sortedSquaredArray mixed negatives");

        int[] out2 = ssa.sortedSquaredArray(new int[]{-7, -3, -1});
        TestUtils.assertArrayEquals(new int[]{1,9,49}, out2, "sortedSquaredArray all negatives");

        int[] out3 = ssa.sortedSquaredArray(new int[]{0, 0, 0});
        TestUtils.assertArrayEquals(new int[]{0,0,0}, out3, "sortedSquaredArray zeros");

        int[] out4 = ssa.sortedSquaredArray(new int[]{1, 2, 3});
        TestUtils.assertArrayEquals(new int[]{1,4,9}, out4, "sortedSquaredArray positives");

        System.out.println("TestSortedSquaredArray: OK");
    }
}
