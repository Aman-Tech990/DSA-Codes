class Solution {
    public int longCommSubstr(String s1, String s2) {
        // // Tabulation --> T.C. : O(n * m) S.C. : O(n * m)
        // int n = s1.length();
        // int m = s2.length();
        // int[][] dp = new int[n+1][m+1];
        // int ans = -1;

        // for (int i=1; i<=n; i++) {
        // for (int j=1; j<=m; j++) {
        // if (s1.charAt(i-1) == s2.charAt(j-1)) {
        // dp[i][j] = 1 + dp[i-1][j-1];
        // } else {
        // dp[i][j] = 0;
        // }
        // ans = Math.max(ans, dp[i][j]);
        // }
        // }

        // return ans;

        // Space-optimized --> T.C. : O(n * m) S.C. : O(m)
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m + 1];
        int ans = -1;

        for (int i = 1; i <= n; i++) {
            int[] curr = new int[m + 1];
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = 0;
                }
                ans = Math.max(ans, curr[j]);
            }
            prev = curr;
        }

        return ans;

    }
}