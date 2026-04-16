class Solution {
    // // Memoization --> T.C. :- O(n * 2) S.C. --> O(n * 2) + O(n)
    // private int getMax(int idx, int canBuy, int n, int[] prices, int[][] dp) {
    //     // Base Case
    //     if (idx == n) {
    //         return 0;
    //     }

    //     if (dp[idx][canBuy] != Integer.MIN_VALUE) {
    //         return dp[idx][canBuy];
    //     }

    //     int profit = 0;
    //     if (canBuy == 1) {
    //         profit = Math.max(
    //             -prices[idx] + getMax(idx+1, 0, n, prices, dp),
    //             0 + getMax(idx+1, 1, n, prices, dp)
    //         );
    //     } else {
    //         profit = Math.max(
    //             prices[idx] + getMax(idx+1, 1, n, prices, dp),
    //             0 + getMax(idx+1, 0, n, prices, dp)
    //         );
    //     }

    //     return dp[idx][canBuy] = profit;

    // }
    
    public int maxProfit(int[] prices) {
    //     // Tabulation --> T.C. :- O(n * 2) S.C. --> O(n * 2)
    //     int n = prices.length;
    //     int[][] dp = new int[n+1][2];
    //     dp[n][0] = 0;
    //     dp[n][1] = 0;

    //     for (int idx=n-1; idx>=0; idx--) {
    //         for (int canBuy = 0; canBuy <= 1; canBuy++) {
    //             int profit = 0;
    //             if (canBuy == 1) {
    //                 profit = Math.max(
    //                     -prices[idx] + dp[idx+1][0],
    //                     0 + dp[idx+1][1]
    //                 );
    //             } else {
    //                 profit = Math.max(
    //                     prices[idx] + dp[idx+1][1],
    //                     0 + dp[idx+1][0]
    //                 );
    //             }
    //             dp[idx][canBuy] = profit;
    //         }
    //     }

    //     return dp[0][1];
    // }

    //     // Space-optimized --> T.C. :- O(n * 2) S.C. --> O(2)
    //     int n = prices.length;
    //     int[] ahead = new int[2];
    //     ahead[0] = 0;
    //     ahead[1] = 0;

    //     for (int idx=n-1; idx>=0; idx--) {
    //         int[] curr = new int[2];
    //         for (int canBuy = 0; canBuy <= 1; canBuy++) {
    //             int profit = 0;
    //             if (canBuy == 1) {
    //                 profit = Math.max(
    //                     -prices[idx] + ahead[0],
    //                     0 + ahead[1]
    //                 );
    //             } else {
    //                 profit = Math.max(
    //                     prices[idx] + ahead[1],
    //                     0 + ahead[0]
    //                 );
    //             }
    //             curr[canBuy] = profit;
    //         }
    //         ahead = curr;
    //     }

    //     return ahead[1];
    // }

        // Variable-optimized --> T.C. :- O(n * 2) S.C. --> O(1)
        int n = prices.length;
        int aheadNotBuy = 0;
        int aheadBuy = 0;

        for (int idx=n-1; idx>=0; idx--) {
            int currNotBuy = Math.max(prices[idx] + aheadBuy, aheadNotBuy);
            int currBuy = Math.max(-prices[idx] + aheadNotBuy, aheadBuy);

            aheadNotBuy = currNotBuy;
            aheadBuy = currBuy;
        }

        return aheadBuy;
    }

}