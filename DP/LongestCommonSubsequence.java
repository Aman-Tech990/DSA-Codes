class Solution {
    // // Memoization --> T.C. = O(m*n) || S.C. = O(m*n) + (m+n)
    // private int getLCS(int i, int j, String text1, String text2, int[][] dp) {
    //     if (i < 0 || j < 0) return 0;

    //     if(dp[i][j] != -1) {
    //         return dp[i][j];
    //     }

    //     if (text1.charAt(i) == text2.charAt(j)) {
    //         dp[i][j] = 1 + getLCS(i-1, j-1, text1, text2, dp);
    //     } else {
    //         dp[i][j] = Math.max(
    //                 getLCS(i-1, j, text1, text2, dp),
    //                 getLCS(i, j-1, text1, text2, dp)
    //             );
    //     }

    //     return dp[i][j];
    // }

    public int longestCommonSubsequence(String text1, String text2) {
    // // Memoization --> T.C. = O(m*n) || S.C. = O(m*n) + (m+n)
    //     int m = text1.length();
    //     int n = text2.length();

    //     int[][] dp = new int[m][n];
    //     for (int[] row: dp) {
    //         Arrays.fill(row, -1);
    //     }

    //     return getLCS(m-1, n-1, text1, text2, dp);

    // // Tabulation --> T.C. = O(m*n) || S.C. = O(m*n)
    //     int m = text1.length();
    //     int n = text2.length();

    //     int[][] dp = new int[m+1][n+1];

    //     for (int i=1; i<=m; i++) {
    //         for (int j=1; j<=n; j++) {

    //             if (text1.charAt(i-1) == text2.charAt(j-1)) {
    //                 dp[i][j] = 1 + dp[i-1][j-1];
    //             } else {
    //                 dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
    //             }

    //         }
    //     }

    //     return dp[m][n];

    // Spcae Optimized (2 Array) --> T.C. = O(m*n) || S.C. = O(n)
        int m = text1.length();
        int n = text2.length();

        int[] prev = new int[n+1];

        for (int i=1; i<=m; i++) {
            int[] curr = new int[n+1];
            for (int j=1; j<=n; j++) {

                if (text1.charAt(i-1) == text2.charAt(j-1)) {
                    curr[j] = 1 + prev[j-1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j-1]);
                }
            }

            prev = curr;
        }

        return prev[n];

    }
}