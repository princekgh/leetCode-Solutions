package tests;

import problems.arrays.SmallestDifference;
import java.util.Arrays;

public class TestSmallestDifference {
    public static void main(String[] args) {
        testBasic();
        testZeroDifference();
        testNegativeNumbers();
        testLargeNumbers();
        System.out.println("TestSmallestDifference: OK");
    }

    private static void testBasic() {
        int[] arrayOne = {-1, 5, 10, 20, 28, 3};
        int[] arrayTwo = {26, 134, 135, 15, 17};
        int[] expected = {28, 26};
        int[] actual = SmallestDifference.smallestDifference(arrayOne, arrayTwo);
        TestUtils.assertArrayEquals(expected, actual, "testBasic");
    }

    private static void testZeroDifference() {
        int[] arrayOne = {10, 0, 20, 25};
        int[] arrayTwo = {30, 15, 11, 20};
        int[] expected = {20, 20};
        int[] actual = SmallestDifference.smallestDifference(arrayOne, arrayTwo);
        TestUtils.assertArrayEquals(expected, actual, "testZeroDifference");
    }

    private static void testNegativeNumbers() {
        int[] arrayOne = {-1, 5, 10, 20, 28, 3};
        int[] arrayTwo = {26, 134, 135, 15, 17, -2};
        int[] expected = {-1, -2};
        int[] actual = SmallestDifference.smallestDifference(arrayOne, arrayTwo);
        TestUtils.assertArrayEquals(expected, actual, "testNegativeNumbers");
    }

    private static void testLargeNumbers() {
        int[] arrayOne = {10, 1000, 9124, 2147483647};
        int[] arrayTwo = {-2147483648, 1032, 2132, 55};
        int[] expected = {1000, 1032};
        int[] actual = SmallestDifference.smallestDifference(arrayOne, arrayTwo);
        TestUtils.assertArrayEquals(expected, actual, "testLargeNumbers");
    }
}
