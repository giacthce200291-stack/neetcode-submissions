class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        if (target < matrix[0][0] || target > matrix[rows - 1][cols - 1]) return false;

        int l = 0, r = cols - 1;
        int rowL = 0, rowR = rows - 1;


        while (rowL <= rowR) {
            int rowM = rowL + (rowR - rowL) / 2;
            if (target < matrix[rowM][0]) {
                rowR = rowM - 1;
            } else if (target > matrix[rowM][cols - 1]) {
                rowL = rowM + 1;
            } else {

                l = 0;
                r = cols - 1;
                while (l <= r) {
                    int m = l + (r - l) / 2;
                    if (matrix[rowM][m] == target) return true;
                    else if (matrix[rowM][m] < target) l = m + 1;
                    else r = m - 1;
                }
                return false;
            }
        }

        return false;
    }
}
