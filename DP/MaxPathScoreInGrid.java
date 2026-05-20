class Solution {
    // // Memoization --> T.C. = O(m*n*k) || S.C. = O(m*n*K) + O(m+n)
    // private int getMax(int i, int j, int k, int m, int n, int[][] grid, int[][][] dp) {
    //     // Base Case
    //     if (i >= m || j >= n) {
    //         return -1;
    //     }

    //     int cost = (grid[i][j] == 0) ? 0 : 1;

    //     if (k < cost) {
    //         return -1;
    //     }

    //     if (i == m - 1 && j == n - 1) {
    //         return grid[i][j];
    //     }

    //     if (dp[i][j][k] != -2) {
    //         return dp[i][j][k];
    //     }

    //     int remaining = k - cost;

    //     // Core Logic
    //     int right = getMax(i, j+1, remaining, m, n, grid, dp);
    //     int down = getMax(i+1, j, remaining, m, n, grid, dp);

    //     int best = Math.max(right, down);

    //     if (best == -1) {
    //         return dp[i][j][k] = -1;
    //     }

    //     return dp[i][j][k] = grid[i][j] + best;
    // }

    public int maxPathScore(int[][] grid, int k) {  
        // Tabulation --> T.C. = O(m*n*k) S.C. = O(m*n*k)   
        int m = grid.length;
        int n = grid[0].length;        
        int[][][] dp = new int[m][n][k + 1];

        for (int[][] mat: dp) {
            for (int[] row: mat) {
                Arrays.fill(row, -1);
            }
        }

        for (int i=m-1; i>=0; i--) {
            for (int j=n-1; j>=0; j--) {
                for (int cost=k; cost>=0; cost--) {

                    int newCost = cost + (grid[i][j] == 0 ? 0 : 1);
                    if (newCost > k) {
                        continue;
                    }

                    if (i == m-1 && j == n-1) {
                        dp[i][j][cost] = grid[i][j];
                        continue;
                    }

                    int right = -1;
                    int down = -1;

                    if (j+1 < n) {
                        right = dp[i][j+1][newCost];
                    }

                    if (i+1 < m) {
                        down = dp[i+1][j][newCost];
                    }

                    int best = Math.max(right, down);
                    
                    if (best != -1) {
                        dp[i][j][cost] = grid[i][j] + best;
                    }
                }
            }
        }

        return dp[0][0][0];
    }
}
