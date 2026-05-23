class Solution {
    // // Memoization --> T.C. = O(n^2) || S.C. = O(n^2) + O(n)
    // private boolean solve(int i, int j, String s, int[][] dp) {
    //     if (i >= j) {
    //         return true;
    //     }

    //     if (dp[i][j] != -1) {
    //         return dp[i][j] == 1 ? true : false;
    //     }

    //     if (s.charAt(i) != s.charAt(j)) {
    //         dp[i][j] = 0;
    //         return false;
    //     }

    //     boolean ans = solve(i+1, j-1, s, dp);
    //     dp[i][j] = ans ? 1 : 0;

    //     return ans;
    // }

    public String longestPalindrome(String s) {
        // // Memoization --> T.C. = O(n^2) || S.C. = O(n^2) + O(n)
        // int n = s.length();
        // int[][] dp = new int[n][n];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }

        // int maxLen = Integer.MIN_VALUE;
        // int sp = -1;

        // for (int i=0; i<n; i++) {
        //     for (int j=i; j<n; j++) {
                
        //         if (solve(i, j, s, dp)) {
        //             if ((j-i+1) > maxLen) {
        //                 maxLen = j-i+1;
        //                 sp = i;
        //             }
        //         }

        //     }
        // }

        // return s.substring(sp, sp+maxLen);

        // Tabulation --> T.C. = O(n^2) || S.C. = O(n^2)
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        // Always palindrome for L=1
        for (int i=0; i<n; i++) {
            dp[i][i] = true;
        }

        // Computing from L=2
        int maxLen = 1;
        int sp = 0;

        for (int L=2; L<=n; L++) {
            for (int i=0; i<n-L+1; i++) {
                int j = i+L-1;

                if (s.charAt(i) == s.charAt(j) && L == 2) {
                    dp[i][j] = true;
                    maxLen = 2;
                    sp = i;
                } else if (s.charAt(i) == s.charAt(j) && dp[i+1][j-1]) {
                    dp[i][j] = true;
                    if (j-i+1 > maxLen) {
                        maxLen = j-i+1;
                        sp = i;
                    }
                } else {
                    dp[i][j] = false;
                }

            }
        }

        return s.substring(sp, sp+maxLen);
    }
}