class Solution {

    private int m;
    private int n;
    private final int MOD = (int)(1e9 + 7);
    private long[][][] dp; 

    private long solve(int i, int j, int[][] grid, int currDir) {
        if (i >= m || j >= n) {
            return 0L;
        }

        if (i == m-1 && j == n-1) {
            return 1L;
        }

        if (dp[i][j][currDir] != -1L) {
            return dp[i][j][currDir];
        }

        if (grid[i][j] == 1) {
            if (currDir == 0) {
                return dp[i][j][currDir] = solve(i+1, j, grid, 1);
            } else {
                return dp[i][j][currDir] = solve(i, j+1, grid, 0);
            }
        }

        long right = solve(i, j+1, grid, 0);
        long down = solve(i+1, j, grid, 1);
        
        return dp[i][j][currDir] = (right + down) % MOD;
    }

    public int uniquePaths(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        dp = new long[m][n][2];

        dp[m-1][n-1][0] = 1L;
        dp[m-1][n-1][1] = 1L;

        for (int i=m-1; i>=0; i--) {
            for (int j=n-1; j>=0; j--) {

                if (i == m-1 && j == n-1) {
                    continue;
                }
                
                if (grid[i][j] == 1) {
                    dp[i][j][0] = (i+1 < m) ? dp[i+1][j][1] : 0L;
                    dp[i][j][1] = (j+1 < n) ? dp[i][j+1][0] : 0L;
                } else {
                    dp[i][j][0] = ( 
                        ((j+1 < n) ? dp[i][j+1][0] : 0L) + 
                        ((i+1 < m) ? dp[i+1][j][1] : 0L)
                    ) % MOD;
                    dp[i][j][1] = dp[i][j][0];
                }

            }
        }

        return (int)dp[0][0][0];

        // for (long[][] subRow: dp) {
        //     for (long[] row: subRow) {
        //         Arrays.fill(row, -1L);
        //     }
        // }

        // return (int)solve(0, 0, grid, 0);
    }
}