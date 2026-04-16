class Solution {
    // // Memoization --> T.C.:- O(N * 2 * 3) S.C.:- O(N * 2 * 3) + O(N) 
    // private int getMax(int idx, int canBuy, int cap, int n, int[] prices, int[][][] dp) {
    //     if (cap == 0) return 0;
    //     if (idx == n) return 0;

    //     if (dp[idx][canBuy][cap] != Integer.MIN_VALUE) {
    //         return dp[idx][canBuy][cap];
    //     }

    //     int profit = 0;    
    //     if (canBuy == 1) {
    //         profit = Math.max(
    //             -prices[idx] + getMax(idx+1, 0, cap, n, prices, dp),
    //             0 + getMax(idx+1, 1, cap, n, prices, dp)
    //         );
    //     } else {
    //         profit = Math.max(
    //             prices[idx] + getMax(idx+1, 1, cap-1, n, prices, dp),
    //             0 + getMax(idx+1, 0, cap, n, prices, dp)
    //         );
    //     }

    //     return dp[idx][canBuy][cap] = profit;
    // }

    public int maxProfit(int[] prices) {
        // // Tabulation --> .C.:- O(N * 2 * 3) S.C.:- O(N * 2 * 3)  
        // int n = prices.length;
        // int[][][] dp = new int[n+1][2][3];

        // // ============================ Base Case ====================================
        // // Keeping for cap = 0
        // for (int i=0; i<n; i++) {
        //     for (int j=0; j<2; j++) {
        //         dp[i][j][0] = 0;
        //     } 
        // }

        // // Keeping for idx = 0
        // for (int i=0; i<2; i++) {
        //     for (int j=0; j<3; j++) {
        //         dp[0][i][j] = 0;
        //     }
        // }

        // // DP
        // for (int idx=n-1; idx>=0; idx--) {
        //     for (int canBuy=0; canBuy<2; canBuy++) {
        //         for (int cap=1; cap<3; cap++) {
        //             int profit = 0;
        //             if (canBuy == 1) {
        //                 profit = Math.max(
        //                     -prices[idx] + dp[idx+1][0][cap],
        //                     0 + dp[idx+1][1][cap]
        //                 );
        //             } else {
        //                 profit = Math.max(
        //                     prices[idx] + dp[idx+1][1][cap-1],
        //                     0 + dp[idx+1][0][cap]
        //                 );
        //             }
        //             dp[idx][canBuy][cap] = profit;
        //         } 
        //     }
        // }
        // return dp[0][1][2];

        // Space-optimized --> .C.:- O(N * 2 * 3) S.C.:- O(2 * 3)  
        int n = prices.length;
        int[][] after = new int[2][3];

        // DP
        for (int idx=n-1; idx>=0; idx--) {
            int[][] curr = new int[2][3];
            for (int canBuy=0; canBuy<2; canBuy++) {
                for (int cap=1; cap<3; cap++) {
                    int profit = 0;
                    if (canBuy == 1) {
                        profit = Math.max(
                            -prices[idx] + after[0][cap],
                            0 + after[1][cap]
                        );
                    } else {
                        profit = Math.max(
                            prices[idx] + after[1][cap-1],
                            0 + after[0][cap]
                        );
                    }
                    curr[canBuy][cap] = profit;
                } 
            }
            after = curr;
        }
        return after[1][2];
    }
}