class Solution {
    // Memoization
    // private int findMin(int[][] grid, int row, int col, int n, int[][] dp) {
    //     if (col < 0 || col >= n) {
    //         return Integer.MAX_VALUE;
    //     }

    //     if (dp[row][col] != Integer.MAX_VALUE) {
    //         return dp[row][col];
    //     }

    //     if (row == n-1) {
    //         return dp[row][col] = grid[n-1][col];
    //     }

    //     int minSum = Integer.MAX_VALUE;
    //     for (int j = 0; j < n; j++) {
    //         if (j != col) {
    //             minSum = Math.min(minSum, findMin(grid, row+1, j, n, dp));
    //         }
    //     }
    //     return dp[row][col] = grid[row][col] + minSum;
    // }

    public int minFallingPathSum(int[][] grid) {
        // int n = grid.length;
        // int minSum = Integer.MAX_VALUE;
        // int[][] dp = new int[n][n]; 
        // for (int[] row: dp) {
        //     Arrays.fill(row, Integer.MAX_VALUE);
        // }
        
        // for (int col=0; col<n; col++) {
        //     minSum = Math.min(minSum, findMin(grid, 0, col, n, dp));
        // }

        // return minSum;

        // Tabulation
        // int n = grid.length;
        // int[][] dp = new int[n][n];

        // for (int j=0; j<n; j++) {
        //     dp[n-1][j] = grid[n-1][j];
        // }

        // for (int i=n-2; i>=0; i--) {
        //     for (int j=n-1; j>=0; j--) {
        //         int currMin = Integer.MAX_VALUE;
        //         for (int k=n-1; k>=0; k--) {
        //             if (k != j) {
        //                 currMin = Math.min(currMin, dp[i+1][k]);
        //             }
        //         }
        //         dp[i][j] = grid[i][j] + currMin;
        //     }
        // }

        // int minSum = Integer.MAX_VALUE;
        // for (int j=0; j<n; j++) {
        //     minSum = Math.min(minSum, dp[0][j]);
        // }

        // return minSum;

        // Space Optimized
        int n = grid.length;
        int[] prev = new int[n];

        for (int j=0; j<n; j++) {
            prev[j] = grid[n-1][j];
        }

        for (int i=n-2; i>=0; i--) {
            int curr[] = new int[n];
            for (int j=n-1; j>=0; j--) {
                int currMin = Integer.MAX_VALUE;
                for (int k=n-1; k>=0; k--) {
                    if (j != k) {
                        currMin = Math.min(currMin, prev[k]);
                    }
                }
                curr[j] = grid[i][j] + currMin;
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