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
    int m, n;
    private int MOD = 1_000_000_007;
    Pair[][] dp;

    private Pair solve(int i, int j, int[][] grid, Pair[][] dp) {
        if (i == m-1 && j == n-1) {
            return new Pair(grid[i][j], grid[i][j]);
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        long maxVal = Long.MIN_VALUE;
        long minVal = Long.MAX_VALUE;

        if (i+1 < m) {
            Pair down = solve(i+1, j, grid, dp);
            long downMax = down.max;
            long downMin = down.min;

            long a = grid[i][j] * downMax;
            long b = grid[i][j] * downMin;

            maxVal = Math.max(maxVal, Math.max(a,b));
            minVal = Math.min(minVal, Math.min(a,b));
        }

        if (j+1 < n) {
            Pair right = solve(i, j+1, grid, dp);
            long rightMax = right.max;
            long rightMin = right.min;

            long a = grid[i][j] * rightMax;
            long b = grid[i][j] * rightMin;

            maxVal = Math.max(maxVal, Math.max(a,b));
            minVal = Math.min(minVal, Math.min(a,b));
        }

        return dp[i][j] = new Pair(maxVal, minVal);

    }

    public int maxProductPath(int[][] grid) {
        // Memoization
        m = grid.length;
        n = grid[0].length;
        dp = new Pair[m][n];
        int maxProd = Integer.MIN_VALUE;
        
        Pair res = solve(0, 0, grid, dp);

        if (res.max < 0) return -1;

        return (int)(res.max % MOD);
    }
}