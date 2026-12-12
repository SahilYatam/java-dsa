// 73. Set Matrix Zeroes

package SearchingAndSorting;

import java.util.*;

class SetZeroes {
    /*
     * // Big of O(m x n) time complexity solution.
     * public static int[][] setZeroes(int[][] matrix) {
     * int m = matrix.length;
     * int n = matrix[0].length;
     * 
     * int[] rows = new int[m];
     * int[] cols = new int[n];
     * 
     * for (int i = 0; i < m; i++) {
     * for (int j = 0; j < n; j++) {
     * if (matrix[i][j] == 0) {
     * rows[i] = 1;
     * cols[j] = 1;
     * }
     * }
     * }
     * 
     * for (int i = 0; i < rows.length; i++) {
     * for (int j = 0; j < cols.length; j++) {
     * if(rows[i] == 1 || cols[j] == 1){
     * matrix[i][j] = 0;
     * }
     * }
     * }
     * 
     * return matrix;
     * }
     */

    // Optimal solution: O(1) auxiliary space
    public static int[][] setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        boolean firstRowZero = false;
        boolean firstColZero = false;

        // Check the first row
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }

        // Check the first col
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }

        // Mark rows and columns using the first row and column
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // Apply the markers to the inner matrix
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Zero the first row if neccssary
        if (firstRowZero) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }
        // Zero the first col if neccssary
        if (firstColZero) {
            for (int j = 0; j < m; j++) {
                matrix[j][0] = 0;
            }
        }

        return matrix;
    }

    public static void main(String[] args) {

        // int[][] matrix = {
        // { 1, 1, 1 },
        // { 1, 0, 1 },
        // { 1, 1, 1 }
        // };
        // Output: [[1,0,1],[0,0,0],[1,0,1]]

        int[][] matrix = {
                { 0, 1, 2, 0 },
                { 3, 4, 5, 2 },
                { 1, 3, 1, 5 }
        };
        // Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]

        int[][] ans = setZeroes(matrix);
        for (int[] row : ans) {
            System.out.println(Arrays.toString(row));
        }

    }
}
