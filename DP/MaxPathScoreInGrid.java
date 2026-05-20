class Solution {

    private int getMax(int i, int j, int k, int m, int n, int[][] grid, int[][][] dp) {
        // Base Case
        if (i >= m || j >= n) {
            return -1;
        }

        int cost = (grid[i][j] == 0) ? 0 : 1;

        if (k < cost) {
            return -1;
        }

        if (i == m - 1 && j == n - 1) {
            return grid[i][j];
        }

        if (dp[i][j][k] != -2) {
            return dp[i][j][k];
        }

        int remaining = k - cost;

        // Core Logic
        int right = getMax(i, j+1, remaining, m, n, grid, dp);
        int down = getMax(i+1, j, remaining, m, n, grid, dp);

        int best = Math.max(right, down);

        if (best == -1) {
            return dp[i][j][k] = -1;
        }

        return dp[i][j][k] = grid[i][j] + best;
    }

    public int maxPathScore(int[][] grid, int k) {        
        int m = grid.length;
        int n = grid[0].length;        
        int[][][] dp = new int[m][n][k + 1];

        for (int[][] mat : dp) {
            for (int[] row : mat) {
                Arrays.fill(row, -2);
            }
        }

        return getMax(0, 0, k, m, n, grid, dp);
    }
}
