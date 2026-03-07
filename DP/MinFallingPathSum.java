class Solution {

    // Memoization
    // private int findMin(int[][] mat, int row, int col, int n, int[][] dp) {
    //     if (col < 0 || col >= n) {
    //         return Integer.MAX_VALUE;
    //     }

    //     if (row == n - 1) {
    //         return dp[row][col] = mat[row][col];
    //     }

    //     if (dp[row][col] != Integer.MAX_VALUE) {
    //         return dp[row][col];
    //     }

    //     int dn = findMin(mat, row+1, col, n, dp);
    //     int ldg = findMin(mat, row+1, col-1, n, dp);
    //     int rdg = findMin(mat, row+1, col+1, n, dp);
    //     return dp[row][col] = mat[row][col] + Math.min(dn, Math.min(ldg, rdg));
    // }

    public int minFallingPathSum(int[][] mat) {
        // int minSum = Integer.MAX_VALUE;
        int n = mat.length;
        // int[][] dp = new int[n][n];
        // for (int[] row: dp) {
        //     Arrays.fill(row, Integer.MAX_VALUE);
        // }

        // for (int j = 0; j<n; j++) {
        //     minSum = Math.min(minSum, findMin(mat, 0, j, n, dp));
        // }


        // Tabulation --> O(n*n) TC & SC
        // for (int j=0; j<n; j++) {
        //     dp[n-1][j] = mat[n-1][j];
        // }

        // for (int i=n-2; i >= 0; i--) {
        //     for (int j=n-1; j >= 0; j--) {
        //         int dn = dp[i+1][j];
        //         int ldg = (j > 0) ? dp[i+1][j-1] : Integer.MAX_VALUE;
        //         int rdg = (j < n-1) ? dp[i+1][j+1] : Integer.MAX_VALUE;
        //         dp[i][j] = mat[i][j] + Math.min(dn, Math.min(ldg, rdg));
        //     }
        // }

        // int minSum = Integer.MAX_VALUE;
        // for (int j=0; j<n; j++) {
        //     minSum = Math.min(minSum, dp[0][j]);
        // }
        // return minSum;

        // Space-Optimized --> O(n) for Space
        int[] prev = new int[n];
        for (int j=0; j<n; j++) {
            prev[j] = mat[n-1][j];
        }

        for (int i=n-2; i>=0; i--) {
            int[] curr = new int[n];
            for (int j=n-1; j>=0; j--) {
                int dn = prev[j];
                int ldg = (j > 0) ? prev[j-1] : Integer.MAX_VALUE;
                int rdg = (j < n-1) ? prev[j+1] : Integer.MAX_VALUE;
                curr[j] = mat[i][j] + Math.min(dn, Math.min(ldg, rdg));
            }
            prev = curr;
        }

        int minSum = Integer.MAX_VALUE;
        for (int j=0; j<n; j++) {
            minSum = Math.min(minSum, prev[j]);
        }

        return minSum;
    }
}