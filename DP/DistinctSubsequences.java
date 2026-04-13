class Solution {
    // // Memoization --> T.C. : O(n*m) S.C. : O(n*m) + O(n+m)
    // private int getDistSubseq(int i, int j, String s, String t, int[][] dp) {
    //     if (j < 0) return 1;
    //     if (i < 0) return 0;

    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }

    //     if (s.charAt(i) == t.charAt(j)) {
    //         return dp[i][j] = getDistSubseq(i-1, j-1, s, t, dp) + getDistSubseq(i-1, j, s, t, dp);
    //     } else {
    //         return dp[i][j] = getDistSubseq(i-1, j, s, t, dp);
    //     }
    // }

    public int numDistinct(String s, String t) {
        // // Tabulation --> T.C. : O(n*m) S.C. : O(n*m)
        // int n = s.length();
        // int m = t.length();
        // int[][] dp = new int[n+1][m+1];

        // // Base Case
        // for (int i=0; i<=n; i++) {
        //     dp[i][0] = 1;
        // }
        // for (int j=1; j<=m; j++) {
        //     dp[0][j] = 0;
        // }

        // // DP
        // for (int i=1; i<=n; i++) {
        //     for (int j=1; j<=m; j++) {
        //         if (s.charAt(i-1) == t.charAt(j-1)) {
        //             dp[i][j] = dp[i-1][j-1] + dp[i-1][j];
        //         } else {
        //             dp[i][j] = dp[i-1][j];
        //         }
        //     }
        // }

        // return dp[n][m];

        // Space Optimized --> T.C. : O(n*m) S.C. : O(m)
        int n = s.length();
        int m = t.length();
        int[] prev = new int[m+1];
        prev[0] = 1;

        // DP (1D - Array Optimized)
        for (int i=1; i<=n; i++) {
            // int[] curr = new int[m+1];
            // curr[0] = 1;
            for (int j=m; j>=1; j--) {
                if (s.charAt(i-1) == t.charAt(j-1)) {
                    prev[j] = prev[j-1] + prev[j];
                } 
                // else {
                //     curr[j] = prev[j];
                // }
            }
            // prev = curr;
        }

        return prev[m];

    }
}