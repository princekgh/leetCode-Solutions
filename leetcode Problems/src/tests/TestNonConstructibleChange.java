package tests;

import problems.arrays.NonConstructibleChange;

public class TestNonConstructibleChange {
    public static void main(String[] args) {
        NonConstructibleChange ncc = new NonConstructibleChange();

        // From AlgoExpert classic example
        int res1 = ncc.nonConstructibleChange(new int[]{5, 7, 1, 1, 2, 3, 22});
        TestUtils.assertEquals(20, res1, "nonConstructibleChange classic");

        TestUtils.assertEquals(1, ncc.nonConstructibleChange(new int[]{}), "empty -> 1");
        TestUtils.assertEquals(1, ncc.nonConstructibleChange(new int[]{2}), "single 2 -> 1");
        TestUtils.assertEquals(7, ncc.nonConstructibleChange(new int[]{1, 1, 1, 1, 1, 1}), "all ones -> next");
        TestUtils.assertEquals(4, ncc.nonConstructibleChange(new int[]{1, 2, 5}), "gap at 4");

        System.out.println("TestNonConstructibleChange: OK");
    }
}
