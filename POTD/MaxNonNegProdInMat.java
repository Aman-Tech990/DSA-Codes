// Memoization
class Pair {
    long max;
    long min;
    public Pair(long max, long min) {
        this.max = max;
        this.min = min;
    }
}

class Solution {
    // Memoization
    // int m, n;
    // private int MOD = 1_000_000_007;
    // Pair[][] dp;

    // private Pair solve(int i, int j, int[][] grid, Pair[][] dp) {
    //     if (i == m-1 && j == n-1) {
    //         return new Pair(grid[i][j], grid[i][j]);
    //     }

    //     if (dp[i][j] != null) {
    //         return dp[i][j];
    //     }

    //     long maxVal = Long.MIN_VALUE;
    //     long minVal = Long.MAX_VALUE;

    //     if (i+1 < m) {
    //         Pair down = solve(i+1, j, grid, dp);
    //         long downMax = down.max;
    //         long downMin = down.min;

    //         long a = grid[i][j] * downMax;
    //         long b = grid[i][j] * downMin;

    //         maxVal = Math.max(maxVal, Math.max(a,b));
    //         minVal = Math.min(minVal, Math.min(a,b));
    //     }

    //     if (j+1 < n) {
    //         Pair right = solve(i, j+1, grid, dp);
    //         long rightMax = right.max;
    //         long rightMin = right.min;

    //         long a = grid[i][j] * rightMax;
    //         long b = grid[i][j] * rightMin;

    //         maxVal = Math.max(maxVal, Math.max(a,b));
    //         minVal = Math.min(minVal, Math.min(a,b));
    //     }

    //     return dp[i][j] = new Pair(maxVal, minVal);

    // }

    public int maxProductPath(int[][] grid) {
        // Memoization
        // m = grid.length;
        // n = grid[0].length;
        // dp = new Pair[m][n];
        // int maxProd = Integer.MIN_VALUE;
        
        // Pair res = solve(0, 0, grid, dp);

        // if (res.max < 0) return -1;

        // return (int)(res.max % MOD);

        // Tabulation
        int m = grid.length;
        int n = grid[0].length;
        int MOD = 1_000_000_007;
        Pair[][] dp = new Pair[m][n];
        int maxProd = Integer.MIN_VALUE;

        dp[0][0] = new Pair(grid[0][0], grid[0][0]);

        // First-Row
        for (int i=1; i<m; i++) {
            long val = grid[i][0];

            long a = dp[i-1][0].max * val;
            long b = dp[i-1][0].min * val;
            dp[i][0] = new Pair(Math.max(a,b), Math.min(a,b));
        }

        // First-col
        for (int j=1; j<n; j++) {
            long val = grid[0][j];

            long a = dp[0][j-1].max * val;
            long b = dp[0][j-1].min * val;
            dp[0][j] = new Pair(Math.max(a,b), Math.min(a,b));
        }

        for (int i=1; i<m; i++) {
            for (int j=1; j<n; j++) {
                long val = grid[i][j];

                long upMax = dp[i-1][j].max * val;
                long upMin = dp[i-1][j].min * val;

                long leftMax = dp[i][j-1].max * val;
                long leftMin = dp[i][j-1].min * val;

                long maxVal = Math.max(Math.max(upMax, upMin), Math.max(leftMax, leftMin));
                long minVal = Math.min(Math.min(upMax, upMin), Math.min(leftMax, leftMin));

                dp[i][j] = new Pair(maxVal, minVal); 
            }
        }

        maxProd = (int)(dp[m-1][n-1].max % MOD);

        return maxProd < 0 ? -1 : maxProd;

    }
}