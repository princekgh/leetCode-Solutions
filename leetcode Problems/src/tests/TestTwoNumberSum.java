package tests;

import problems.arrays.TwoNumberSum;
import java.util.Arrays;

public class TestTwoNumberSum {
    public static void main(String[] args) {
        TwoNumberSum solver = new TwoNumberSum();

        int[] out1 = solver.twoNumbers(new int[]{2, 7, 11, 15}, 9);
        Arrays.sort(out1);
        TestUtils.assertArrayEquals(new int[]{2,7}, out1, "twoNumbers basic");

        int[] out2 = solver.twoNumbers(new int[]{3, 2, 4}, 6);
        Arrays.sort(out2);
        TestUtils.assertArrayEquals(new int[]{2,4}, out2, "twoNumbers another");

        int[] out3 = solver.twoNumbers(new int[]{1, 2, 3}, 100);
        TestUtils.assertEquals(0, out3.length, "twoNumbers no solution returns empty");

        System.out.println("TestTwoNumberSum: OK");
    }
}
