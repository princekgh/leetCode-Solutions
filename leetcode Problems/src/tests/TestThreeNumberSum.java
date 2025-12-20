package tests;

import problems.arrays.ThreeNumberSum;
import java.util.List;
import java.util.Arrays;

public class TestThreeNumberSum {
    public static void main(String[] args) {
        testBasic();
        testNoTriplets();
        testSmallArray();
        System.out.println("TestThreeNumberSum: OK");
    }

    private static void testBasic() {
        int[] array = {12, 3, 1, 2, -6, 5, -8, 6};
        int targetSum = 0;
        List<Integer[]> expected = Arrays.asList(
            new Integer[]{-8, 2, 6},
            new Integer[]{-8, 3, 5},
            new Integer[]{-6, 1, 5}
        );
        List<Integer[]> actual = ThreeNumberSum.threeNumberSum(array, targetSum);
        assertResultEquals(expected, actual, "testBasic");
    }

    private static void testNoTriplets() {
        int[] array = {1, 2, 3};
        int targetSum = 100;
        List<Integer[]> actual = ThreeNumberSum.threeNumberSum(array, targetSum);
        TestUtils.assertEquals(0, actual.size(), "testNoTriplets should return empty list");
    }

    private static void testSmallArray() {
        int[] array = {1, 2};
        int targetSum = 3;
        List<Integer[]> actual = ThreeNumberSum.threeNumberSum(array, targetSum);
        TestUtils.assertEquals(0, actual.size(), "testSmallArray (length < 3) should return empty list");
    }

    private static void assertResultEquals(List<Integer[]> expected, List<Integer[]> actual, String msg) {
        TestUtils.assertEquals(expected.size(), actual.size(), msg + " - size mismatch");
        for (int i = 0; i < expected.size(); i++) {
            Integer[] expTriplet = expected.get(i);
            Integer[] actTriplet = actual.get(i);
            TestUtils.assertEquals(expTriplet.length, actTriplet.length, msg + " - triplet " + i + " length mismatch");
            for (int j = 0; j < expTriplet.length; j++) {
                if (!expTriplet[j].equals(actTriplet[j])) {
                    throw new AssertionError(msg + " - triplet " + i + " mismatch at index " + j + 
                        ": expected=" + expTriplet[j] + ", actual=" + actTriplet[j]);
                }
            }
        }
    }
}
