package problems.arrays;

public class TransposeMatrix {
    /**
     * LeetCode #867 — Transpose Matrix
     *
     * Given an m x n integer matrix, return the transpose of the matrix.
     *
     * Approach:
     * - Allocate an output matrix of size n x m.
     * - For every cell (i, j) in the input, write its value to (j, i) in the output.
     *
     * Complexity:
     * - Time: O(m * n) — we touch every element once.
     * - Space: O(m * n) for the output matrix (required by the problem statement).
     *
     * Link: https://leetcode.com/problems/transpose-matrix/
     */
    public int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] transposed = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }
}
