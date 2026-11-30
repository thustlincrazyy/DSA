class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;       // rows
        int m = matrix[0].length;    // columns

        boolean[] row = new boolean[n];
        boolean[] col = new boolean[m];

        // Step 1: find where the zeros are
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] == 0) {
                    row[i] = true;
                    col[j] = true;
                }
            }
        }

        // Step 2: zero out those rows and columns
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (row[i] || col[j]) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}