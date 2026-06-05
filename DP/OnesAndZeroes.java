class Solution {
    // // Memoization --> T.C. = O(len * m * n) || S.C. = O(len * m * n) + O(n)
    // private int solve(int idx, int usedZero, int usedOne,
    //                   int m, int n,
    //                   int[][] count,
    //                   Integer[][][] dp) {

    //     if (idx == count.length) {
    //         return 0;
    //     }

    //     if (dp[idx][usedZero][usedOne] != null) {
    //         return dp[idx][usedZero][usedOne];
    //     }

    //     int skip = solve(idx + 1, usedZero, usedOne,
    //                      m, n, count, dp);

    //     int take = 0;

    //     int zeros = count[idx][0];
    //     int ones = count[idx][1];

    //     int newZero = usedZero + zeros;
    //     int newOne = usedOne + ones;

    //     if (newZero <= m && newOne <= n) {
    //         take = 1 + solve(idx + 1,
    //                          newZero,
    //                          newOne,
    //                          m, n,
    //                          count, dp);
    //     }

    //     return dp[idx][usedZero][usedOne] =
    //             Math.max(skip, take);
    // }

    public int findMaxForm(String[] strs, int m, int n) {
    // // Memoization --> T.C. = O(len * m * n) || S.C. = O(len * m * n) + O(n)
    //     int len = strs.length;

    //     // Precompute zeros and ones
    //     int[][] count = new int[len][2];

    //     for (int i = 0; i < len; i++) {
    //         for (char ch : strs[i].toCharArray()) {
    //             if (ch == '0') {
    //                 count[i][0]++;
    //             } else {
    //                 count[i][1]++;
    //             }
    //         }
    //     }

    //     Integer[][][] dp = new Integer[len][m + 1][n + 1];

    //     return solve(0, 0, 0, m, n, count, dp);

    // Tabulation --> T.C. = O(len * m * n) || S.C. = O(len * m * n) 
        int len = strs.length;
        
        // Precompute count of zeros and ones
        int[][] count = new int[len][2];
        for (int i=0; i<len; i++) {
            for (char ch: strs[i].toCharArray()) {
                if (ch == '0') {
                    count[i][0]++;
                } else {
                    count[i][1]++;
                }
            }
        }

        int[][][] dp = new int[len+1][m+1][n+1];

        for (int idx=len-1; idx>=0; idx--) {

            for (int noZeros=m; noZeros>=0; noZeros--) {
                for (int noOnes=n; noOnes>=0; noOnes--) {

                    int skip = dp[idx+1][noZeros][noOnes];
                    int take = 0;

                    int zeros = count[idx][0];
                    int ones = count[idx][1];

                    int newZeros = noZeros + zeros;
                    int newOnes = noOnes + ones;

                    if (newZeros <= m && newOnes <= n) {
                        take = 1 + dp[idx+1][newZeros][newOnes];
                    }

                    dp[idx][noZeros][noOnes] = Math.max(skip, take);
                }
            }
        } 

        return dp[0][0][0];
    }
}