class Solution {
    // // Memoization ---> T.C. :- O(n * m) S.C. :- O(n * m) + O(n + m)
    // private int getMin(int i, int j, String word1, String word2, int[][] dp) {
    //     if (i < 0) return j+1;
    //     if (j < 0) return i+1;

    //     if (dp[i][j] != Integer.MAX_VALUE) {
    //         return dp[i][j];
    //     }

    //     if (word1.charAt(i) == word2.charAt(j)) {
    //         return dp[i][j] = getMin(i-1, j-1, word1, word2, dp);
    //     }

    //     return dp[i][j] = Math.min(
    //         1 + getMin(i, j-1, word1, word2, dp), 
    //         Math.min(
    //             1 + getMin(i-1, j, word1, word2, dp),
    //             1 + getMin(i-1, j-1, word1, word2, dp)
    //         )
    //     );

    // }

    public int minDistance(String word1, String word2) {
        // // Tabulation T.C. :- O(n * m) S.C. :- O(n * m) 
        // int n = word1.length();
        // int m = word2.length();
        // int[][] dp = new int[n+1][m+1];

        // // Base case
        // for (int i=0; i<=n; i++) {
        //     dp[i][0] = i;
        // }
        // for (int j=0; j<=m; j++) {
        //     dp[0][j] = j;
        // }

        // for (int i=1; i<=n; i++) {
        //     for (int j=1; j<=m; j++) {
        //         if (word1.charAt(i-1) == word2.charAt(j-1)) {
        //             dp[i][j] = dp[i-1][j-1];
        //         } else {
        //             dp[i][j] = Math.min(
        //                 1 + dp[i][j-1],
        //                 Math.min(
        //                     1 + dp[i-1][j],
        //                     1+ dp[i-1][j-1]
        //                 )
        //             );
        //         }
        //     }
        // }

        // return dp[n][m];

        // Space-optimized T.C. :- O(n * m) S.C. :- O(n * m) + O(m)
        int n = word1.length();
        int m = word2.length();
        int[] prev = new int[m+1];

        // Base case
        for (int j = 0; j <= m; j++) {
            prev[j] = j;
        }

        for (int i=1; i<=n; i++) {
            int[] curr = new int[m+1];
            curr[0] = i;
            for (int j=1; j<=m; j++) {
                if (word1.charAt(i-1) == word2.charAt(j-1)) {
                    curr[j] = prev[j-1];
                } else {
                    curr[j] = Math.min(
                        1 + curr[j-1],
                        Math.min(
                            1 + prev[j],
                            1 + prev[j-1]
                        )
                    );
                }
            }
            prev = curr;
        }

        return prev[m];

    }
}