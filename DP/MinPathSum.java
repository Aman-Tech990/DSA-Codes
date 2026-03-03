class Solution {
    // Memoization
    // private int getMin(int[][] grid, int[][] dp, int row, int col) {
    //     if (row == 0 && col == 0) return grid[row][col];
    //     if (row < 0 || col < 0) return Integer.MAX_VALUE;

    //     if (dp[row][col] != -1) {
    //         return dp[row][col];
    //     }

    //     int up = getMin(grid, dp, row-1, col);
    //     int left = getMin(grid, dp, row, col-1);
    //     int minPath = grid[row][col] + Math.min(up, left);

    //     return dp[row][col] = minPath;
    // }

    public int minPathSum(int[][] grid) {
        // int n = grid.length, m = grid[0].length;
        // int[][] dp = new int[n][m];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }
        // return getMin(grid, dp, n-1, m-1);

        // // Tabulation
        // int n = grid.length, m = grid[0].length;
        // int[][] dp = new int[n][m];

        // for (int i=0; i<n; i++) {
        //     for (int j=0; j<m; j++) {
        //         if (i == 0 && j == 0) dp[i][j] = grid[i][j];
        //         else if (i < 0 || j < 0) dp[i][j] = Integer.MAX_VALUE;
        //         else {
        //             int up = (i > 0) ? dp[i-1][j] : Integer.MAX_VALUE;  
        //             int left = (j > 0) ? dp[i][j-1] : Integer.MAX_VALUE;
        //             dp[i][j] = grid[i][j] + Math.min(up, left);  
        //         }
        //     }
        // }
        // return dp[n-1][m-1];

        // Space-optimized
        int n = grid.length, m = grid[0].length;
        int[] prev = new int[m];

        for (int i=0; i<n; i++) {
            int[] curr = new int[m];
            for (int j=0; j<m; j++) {
                if (i == 0 && j == 0) curr[j] = grid[i][j];
                else if (i < 0 || j < 0) curr[j] = Integer.MAX_VALUE;
                else {
                    int up = (i > 0) ? prev[j] : Integer.MAX_VALUE;
                    int left = (j > 0) ? curr[j-1] : Integer.MAX_VALUE;
                    curr[j] = grid[i][j] + Math.min(up, left);
                }
            }
            prev = curr;
        }
        return prev[m-1];
    }
}