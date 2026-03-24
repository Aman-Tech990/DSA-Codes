class Solution {
    private int MOD = 12345;

    public int[][] constructProductMatrix(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int[][] prod = new int[n][m];

        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                prod[i][j] = suffix;
                int val = grid[i][j] % MOD;
                suffix = (suffix * val) % MOD;
            }
        }

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                prod[i][j] = (prod[i][j] * prefix) % MOD;
                int val = grid[i][j] % MOD;
                prefix = (prefix * val) % MOD;
            }
        }

        return prod;

    }
}