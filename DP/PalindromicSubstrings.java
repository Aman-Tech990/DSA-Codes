class Solution {
    // // Memoization ---> T.C. :- O(n * n) + O(n) || S.C. :- O(n * n) + O(n)
    // private boolean countWays(int i, int j, String s, int[][] dp) {
        
    //     if (i >= j) return true;

    //     if (dp[i][j] != -1) {
    //         return dp[i][j] == 1;
    //     }

    //     if (s.charAt(i) == s.charAt(j)) {
    //         boolean res = countWays(i+1, j-1, s, dp);
    //         dp[i][j] = res == true ? 1 : 0;
    //         return res;
    //     }

    //     dp[i][j] = 0;
    //     return false;
    // }

    public int countSubstrings(String s) {
    // Tabulation --> T.C. :- O(n * n) || S.C. :- O(n * n)
        int n = s.length();

        boolean[][] dp = new boolean[n][n];

        int count = 0;
        for (int L=1; L<=n; L++) {
            for (int i=0; i+L-1<n; i++) {

                int j = i + L -1;

                if (i == j) {
                    dp[i][j] = true;
                } else if (i+1 == j) {
                    dp[i][j] = s.charAt(i) == s.charAt(j);
                } else {
                    dp[i][j] = (s.charAt(i) == s.charAt(j)) && (dp[i+1][j-1]);
                }

                if (dp[i][j]) {
                    count++;
                }
            }
        }
    
        return count;
    }
}