class Solution {
    // // Memoization
    // private int solve(int i, int j1, int j2, int m, int n, int[][] grid, int[][][] dp) {
    //     if (j1 < 0 || j1 >= n || j2 < 0 || j2 >= n) {
    //         return Integer.MIN_VALUE;
    //     }

    //     if (i == m-1) {
    //         if (j1 == j2) return grid[i][j1];
    //         else return grid[i][j1] + grid[i][j2];
    //     }

    //     if (dp[i][j1][j2] != -1) {
    //         return dp[i][j1][j2];
    //     }

    //     int maxi = Integer.MIN_VALUE;
    //     for(int dj1 = -1; dj1 <= 1; dj1++) {
    //         for (int dj2 = -1; dj2 <= 1; dj2++) {
    //             int val = 0;
    //             if (j1 == j2) val = grid[i][j1];
    //             else val = grid[i][j1] + grid[i][j2];
    //             int next = solve(i+1, j1+dj1, j2+dj2, m, n, grid, dp);
    //             if (next != Integer.MIN_VALUE) {
    //                 val += next;
    //                 maxi = Math.max(maxi, val);
    //             }   
    //         }
    //     }
    //     return dp[i][j1][j2] = maxi;
    // }

    public int cherryPickup(int[][] grid) {
        // Memoization
        int m = grid.length, n = grid[0].length;

        int[][][] dp = new int[m][n][n];
        // Memoization Configiuration
        // for(int[][] row: dp) {
        //     for(int[] subRow: row) {
        //         Arrays.fill(subRow, -1);
        //     }
        // }

        // return solve(0, 0, n-1, m, n, grid, dp);

        // Tabulation
        for (int j1 = 0; j1 < n; j1++) {
            for (int j2 = 0; j2 < n; j2++) {
                if (j1 == j2) dp[m-1][j1][j2] = grid[m-1][j1];
                else dp[m-1][j1][j2] = grid[m-1][j1] + grid[m-1][j2];
            }
        }

        for (int i = m - 2; i >= 0; i--) {
            for (int j1 = 0; j1 < n; j1++) {
                for (int j2 = 0; j2 < n; j2++) {

                    int maxi = Integer.MIN_VALUE;

                    for (int dj1 = -1; dj1 <= 1; dj1++) {
                        for (int dj2 = -1; dj2 <= 1; dj2++) {

                            int nj1 = j1 + dj1;
                            int nj2 = j2 + dj2;

                            if (nj1 >= 0 && nj1 < n && nj2 >= 0 && nj2 < n) {

                                int val;
                                if (j1 == j2) val = grid[i][j1];
                                else val = grid[i][j1] + grid[i][j2];

                                val += dp[i+1][nj1][nj2];

                                maxi = Math.max(maxi, val);
                            }
                        }
                    }

                    dp[i][j1][j2] = maxi;
                }
            }
        }

        return dp[0][0][n-1];
    }
}