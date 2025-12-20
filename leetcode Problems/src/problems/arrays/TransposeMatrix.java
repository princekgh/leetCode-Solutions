package problems.arrays;

/**
 * Transpose Matrix
 *
 * Problem Statement:
 * Given a 2D array of integers (a matrix), write a function that returns the
 * transpose of the matrix. The transpose of a matrix is a new matrix whose
 * columns are the rows of the original matrix and whose rows are the columns
 * of the original matrix.
 *
 * LeetCode Link: https://leetcode.com/problems/transpose-matrix/
 *
 * Example:
 * Input: matrix = [[1, 2, 3], [4, 5, 6]]
 * Output: [[1, 4], [2, 5], [3, 6]]
 *
 * Logic Explanation:
 * 1. Determine the number of rows and columns in the original matrix.
 * 2. Create a new result matrix with dimensions swapped (columns x rows).
 * 3. Iterate through each cell (i, j) of the original matrix:
 *    - Assign the value at matrix[i][j] to the cell at result[j][i].
 * 4. Return the result matrix.
 *
 * Time Complexity: O(n * m) - where n is the number of rows and m is the number of columns.
 * Space Complexity: O(n * m) - for the new transposed matrix.
 */
public class TransposeMatrix {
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
