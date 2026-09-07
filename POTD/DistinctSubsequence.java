class Solution {

    private long solve(String s, String t, int i, int j, long[][] dp) {
        if (j == 0) return 1;
        if (i == 0) return 0;

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        if (s.charAt(i-1) == t.charAt(j-1)) {
            return dp[i][j] = solve(s, t, i-1, j-1, dp) +
                              solve(s, t, i-1, j, dp);
        } else {
            return dp[i][j] = solve(s, t, i-1, j, dp);
        }
    }

    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();

        // long[][] dp = new long[m+1][n+1];
        // for (long[] row: dp) {
        //     Arrays.fill(row, -1L);
        // }

        // return (int)solve(s, t, m, n, dp);
        // long[][] dp = new long[m+1][n+1];
        // for (int i = 0; i <= m; i++) {
        //     dp[i][0] = 1;
        // }

        long[] prev = new long[n+1];
        prev[0] = 1;

        for (int i=1; i<=m; i++) {
            long[] curr = new long[n+1];
            curr[0] = 1;
            for (int j=1; j<=n; j++) {
                if (s.charAt(i-1) == t.charAt(j-1)) {
                    curr[j] = prev[j-1] + prev[j];
                } else {
                    curr[j] = prev[j];
                }
            }
            prev = curr;
        }

        return (int)prev[n];
    }
}