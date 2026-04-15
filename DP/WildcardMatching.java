class Solution {
    // // Memoization --> T.C. :- O(n*m) S.C --> O(n*m) + O(n+m)
    // private int matches(int i, int j, String s, String p, int[][] dp) {
    //     // Base cases
    //     if (i < 0 && j < 0) return 1;
    //     if (j < 0 && i >= 0) return 0;

    //     if (i < 0 && j >= 0) {
    //         for (int k = 0; k <= j; k++) {
    //             if (p.charAt(k) != '*') return 0;
    //         }
    //         return 1;
    //     }

    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }

    //     if (s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
    //         return dp[i][j] = matches(i-1, j-1, s, p, dp);
    //     } else if (p.charAt(j) == '*') {
    //         int ans1 = matches(i-1, j, s, p, dp);
    //         int ans2 = matches(i, j-1, s, p, dp);
    //         return dp[i][j] = (ans1 == 1 || ans2 == 1) ? 1 : 0;
    //     }

    //     return dp[i][j] = 0;
    // }

    public boolean isMatch(String s, String p) {
        // Tabulation --> T.C. :- O(n*m) S.C --> O(n*m)
        int n = s.length();
        int m = p.length();
        boolean[][] dp = new boolean[n+1][m+1];

        // Base Cases
        dp[0][0] = true;
        for (int i=1; i<=n; i++) {
            dp[i][0] = false;
        }
        for (int j=1; j<=m; j++) {
            boolean flag = true;
            for (int k=0; k<j; k++) {
                if (p.charAt(k) != '*') {
                    flag = false;
                    break;
                }
            }
            dp[0][j] = flag;
        }


        for (int i=1; i<=n; i++) {
            for (int j=1; j<=m; j++) {
                if (s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?') {
                    dp[i][j] = dp[i-1][j-1];
                } else if (p.charAt(j-1) == '*') {
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                } else {
                    dp[i][j] = false;
                }
            }
        }

        return dp[n][m];

    }
}