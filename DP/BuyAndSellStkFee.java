class Solution {
    // // Memoization --> T.C. :- O(N * 2) S.C. :- O(N * 2) + O(N)
    // private int getMax(int idx, int canBuy, int n, int fee, int[] prices, int[][] dp) {
    //     if (idx >= n) return 0;

    //     if (dp[idx][canBuy] != Integer.MIN_VALUE) {
    //         return dp[idx][canBuy];
    //     }

    //     int profit = 0;
    //     if (canBuy == 1) {
    //         profit = Math.max(
    //             -prices[idx] + getMax(idx+1, 0, n, fee, prices, dp),
    //             0 + getMax(idx+1, 1, n, fee, prices, dp)
    //         );
    //     } else {
    //         profit = Math.max(
    //             (prices[idx] - fee) + getMax(idx+1, 1, n, fee, prices, dp),
    //             0 + getMax(idx+1, 0, n, fee, prices, dp)
    //         );
    //     }

    //     return dp[idx][canBuy] = profit;

    // }

    public int maxProfit(int[] prices, int fee) {
        // // Tabulation --> T.C. :- O(N * 2) S.C. :- O(N * 2)
        // int n = prices.length;
        // int[][] dp = new int[n+1][2];
        // dp[n][0] = 0;
        // dp[n][1] = 0;

        // for (int idx=n-1; idx>=0; idx--) {
        //     for (int canBuy=0; canBuy<=1; canBuy++) {
        //         int profit = 0;
        //         if (canBuy == 1) {
        //             profit = Math.max(
        //                 -prices[idx] + dp[idx+1][0],
        //                 0 + dp[idx+1][1]
        //             );
        //         } else {
        //             profit = Math.max(
        //                 (prices[idx] - fee) + dp[idx+1][1],
        //                 0 + dp[idx+1][0]
        //             );
        //         }
        //         dp[idx][canBuy] = profit;
        //     }
        // }
        // return dp[0][1];

        // Space-optimized --> T.C. :- O(N * 2) S.C. :- O(2)
        int n = prices.length;
        int[] after = new int[2];

        for (int idx=n-1; idx>=0; idx--) {
            int curr[] = new int[2];
            for (int canBuy=0; canBuy<=1; canBuy++) {
                int profit = 0;
                if (canBuy == 1) {
                    profit = Math.max(
                        -prices[idx] + after[0],
                        0 + after[1]
                    );
                } else {
                    profit = Math.max(
                        (prices[idx] - fee) + after[1],
                        0 + after[0]
                    );
                }
                curr[canBuy] = profit;
            }
            after = curr;
        }
        return after[1];
    }
}