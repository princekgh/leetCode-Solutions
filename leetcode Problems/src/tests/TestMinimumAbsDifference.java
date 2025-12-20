package tests;

import problems.arrays.MinimumAbsDifference;
import java.util.List;
import java.util.Arrays;

public class TestMinimumAbsDifference {
    public static void main(String[] args) {
        testCase1();
        testCase2();
        testCase3();
        System.out.println("TestMinimumAbsDifference: OK");
    }

    private static void testCase1() {
        MinimumAbsDifference solver = new MinimumAbsDifference();
        int[] arr = {4, 2, 1, 3};
        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(2, 3),
            Arrays.asList(3, 4)
        );
        List<List<Integer>> actual = solver.minimumAbsDifference(arr);
        assertResultEquals(expected, actual, "testCase1");
    }

    private static void testCase2() {
        MinimumAbsDifference solver = new MinimumAbsDifference();
        int[] arr = {1, 3, 6, 10, 15};
        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(1, 3)
        );
        List<List<Integer>> actual = solver.minimumAbsDifference(arr);
        assertResultEquals(expected, actual, "testCase2");
    }

    private static void testCase3() {
        MinimumAbsDifference solver = new MinimumAbsDifference();
        int[] arr = {3, 8, -10, 23, 19, -4, -14, 27};
        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(-14, -10),
            Arrays.asList(19, 23),
            Arrays.asList(23, 27)
        );
        List<List<Integer>> actual = solver.minimumAbsDifference(arr);
        assertResultEquals(expected, actual, "testCase3");
    }

    private static void assertResultEquals(List<List<Integer>> expected, List<List<Integer>> actual, String msg) {
        TestUtils.assertEquals(expected.size(), actual.size(), msg + " - size mismatch");
        for (int i = 0; i < expected.size(); i++) {
            List<Integer> expPair = expected.get(i);
            List<Integer> actPair = actual.get(i);
            TestUtils.assertEquals(expPair.size(), actPair.size(), msg + " - pair " + i + " size mismatch");
            for (int j = 0; j < expPair.size(); j++) {
                if (!expPair.get(j).equals(actPair.get(j))) {
                    throw new AssertionError(msg + " - pair " + i + " mismatch at index " + j + 
                        ": expected=" + expPair.get(j) + ", actual=" + actPair.get(j));
                }
            }
        }
    }
}
