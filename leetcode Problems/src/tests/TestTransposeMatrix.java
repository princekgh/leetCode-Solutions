package tests;

import problems.arrays.TransposeMatrix;

public class TestTransposeMatrix {
    public static void main(String[] args) {
        TransposeMatrix tm = new TransposeMatrix();

        // 1) Rectangular 2x3 -> 3x2
        int[][] m1 = new int[][]{
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] e1 = new int[][]{
            {1, 4},
            {2, 5},
            {3, 6}
        };
        assertMatrixEquals(e1, tm.transposeMatrix(m1), "transposeMatrix rectangular 2x3");

        // 2) Square 3x3
        int[][] m2 = new int[][]{
            {1, 0, -1},
            {2, 3, 4},
            {5, 6, 7}
        };
        int[][] e2 = new int[][]{
            {1, 2, 5},
            {0, 3, 6},
            {-1, 4, 7}
        };
        assertMatrixEquals(e2, tm.transposeMatrix(m2), "transposeMatrix square 3x3");

        // 3) 1x1
        int[][] m3 = new int[][]{{42}};
        int[][] e3 = new int[][]{{42}};
        assertMatrixEquals(e3, tm.transposeMatrix(m3), "transposeMatrix 1x1");

        // 4) 1xN -> Nx1
        int[][] m4 = new int[][]{{7, 8, 9}};
        int[][] e4 = new int[][]{{7}, {8}, {9}};
        assertMatrixEquals(e4, tm.transposeMatrix(m4), "transposeMatrix 1xN");

        // 5) Nx1 -> 1xN
        int[][] m5 = new int[][]{{-3}, {0}, {11}};
        int[][] e5 = new int[][]{{-3, 0, 11}};
        assertMatrixEquals(e5, tm.transposeMatrix(m5), "transposeMatrix Nx1");

        System.out.println("TestTransposeMatrix: OK");
    }

    private static void assertMatrixEquals(int[][] expected, int[][] actual, String msg) {
        if (expected == null && actual == null) return;
        if (expected == null || actual == null) {
            throw new AssertionError(msg + " | one of the matrices is null");
        }
        if (expected.length != actual.length) {
            throw new AssertionError(msg + " | row count differs: expected=" + expected.length + ", actual=" + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            tests.TestUtils.assertArrayEquals(expected[i], actual[i], msg + " | row " + i + " differs");
        }
    }
}
