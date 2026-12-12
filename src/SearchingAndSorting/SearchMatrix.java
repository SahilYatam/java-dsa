// 74. Search a 2D Matrix

package SearchingAndSorting;

class SearchMatrix {
    public static boolean searchMatrix(int[][] matrix, int target) {
        // m is row length and n is col length
        int m = matrix.length;
        int n = matrix[0].length;

        // left and right pointers
        int left = 0;
        int right = m * n - 1;

        while (left <= right) {
            // Calculate mid
            int mid = left + (right - left) / 2;

            // Convert mid into row and col
            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] < target) {
                left = mid + 1;
            } else if (matrix[row][col] > target) {
                right = mid - 1;
            } else {
                return true;
            }

        }

        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        int target = 3;
        // Output: true

        System.out.println(searchMatrix(matrix, target));

        // for(int row = 0; row < matrix.length; row++){
        // for(int col = 0; col < matrix[row].length; col++){
        // System.out.println(matrix[row][col] + " ");
        // }
        // }

    }
}
