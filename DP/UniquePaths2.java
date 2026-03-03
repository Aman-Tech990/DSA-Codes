class Solution {

    // private int getUnique(int[][] grid, int[][] dp, int i, int j) {

    // if (i < 0 || j < 0) return 0;

    // if (grid[i][j] == 1) return 0;

    // if (i == 0 && j == 0) return 1;

    // if (dp[i][j] != -1) return dp[i][j] ;

    // int up = getUnique(grid, dp, i-1, j);
    // int left = getUnique(grid, dp, i, j-1);
    // return dp[i][j] = up+left;
    // }

    public int uniquePaths(int[][] grid) {
        // Memoization
        // int n = grid.length, m = grid[0].length;
        // int[][] dp = new int[n][m];
        // for (int row=0; row<n; row++) {
        // Arrays.fill(dp[row], -1);
        // }

        // return getUnique(grid, dp, n-1, m-1);

        // Tabulation
        // int n = grid.length, m = grid[0].length;
        // int[][] dp = new int[n][m];

        // for (int[] row: dp) {
        // Arrays.fill(row, -1);
        // }

        // for (int i=0; i<n; i++) {
        // for (int j=0; j<m; j++) {

        // if (grid[i][j] == 1) {
        // dp[i][j] = 0;
        // }

        // else if(i == 0 && j == 0) {
        // dp[i][j] = 1;
        // } else {
        // int up = 0, left = 0;

        // if (i>0) up = dp[i-1][j];
        // if (j>0) left = dp[i][j-1];

        // dp[i][j] = up+left;
        // }
        // }
        // }

        // return dp[n-1][m-1];

        // Space-optimized
        int n = grid.length, m = grid[0].length;
        int[] prev = new int[m];

        for (int i = 0; i < n; i++) {
            int[] temp = new int[m];

            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    temp[j] = 0;
                } else if (i == 0 && j == 0) {
                    temp[j] = 1;
                } else {
                    int up = prev[j];
                    int left = (j > 0) ? temp[j - 1] : 0;
                    temp[j] = up + left;
                }
            }
            prev = temp;
        }

        return prev[m - 1];
    }
};