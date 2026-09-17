class Solution {

    private int MOD = 1_000_000_007;

    private int solve(int n, int k, int i, int[][] dp) {
        if (k == 0) {
            return 1;
        }
        if (i >= n) {
            return 0;
        }

        if (dp[k][i] != -1) {
            return dp[k][i];
        }

        int take = 0;
        for (int j = i + 1; j <= n - 1; j++) {
            take = (take + solve(n, k - 1, j, dp)) % MOD;
        }

        int skip = solve(n, k, i + 1, dp);

        return dp[k][i] = (take + skip) % MOD;
    }

    public int numberOfSets(int n, int K) {
        int[][] dp = new int[K + 1][n + 1];
        // for (int[] row: dp) {
        // Arrays.fill(row, -1);
        // }

        for (int i = 0; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int k = 1; k <= K; k++) {

            int[] prev = new int[n + 1];
            for (int x = n - 1; x >= 0; x--) {
                prev[x] = (prev[x + 1] + dp[k - 1][x]) % MOD;
            }

            for (int i = n - 1; i >= 0; i--) {

                int take = prev[i + 1];
                int skip = dp[k][i + 1];
                dp[k][i] = (take + skip) % MOD;
            }

        }

        return dp[K][0];
    }
}