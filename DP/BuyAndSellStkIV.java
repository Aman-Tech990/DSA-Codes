class Solution {
    // // Memoization --> T.C.:- O(N * 2 * 3) S.C.:- O(N * 2 * K) + O(N) 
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

    public int maxProfit(int k, int[] prices) {
        // // Memoization
        // int n = prices.length;

        // if (k >= n / 2) {
        //     int profit = 0;
        //     for (int i = 1; i < n; i++) {
        //         if (prices[i] > prices[i-1]) {
        //             profit += prices[i] - prices[i-1];
        //         }
        //     }
        //     return profit;
        // }

        // int[][][] dp = new int[n][2][k+1];
        // for (int[][] row: dp) {
        //     for (int[] subRow: row) {
        //         Arrays.fill(subRow, Integer.MIN_VALUE);
        //     }
        // }
        // return getMax(0, 1, k, n, prices, dp);

        // // Tabulation --> .C.:- O(N * 2 * k) S.C.:- O(N * 2 * k)  
        // int n = prices.length;
        // int[][][] dp = new int[n+1][2][k+1];

        // // If k >= n/2 --> unlimited transactions
        // if (k >= n / 2) {
        //     int profit = 0;
        //     for (int i = 1; i < n; i++) {
        //         if (prices[i] > prices[i-1]) {
        //             profit += prices[i] - prices[i-1];
        //         }
        //     }
        //     return profit;
        // }

        // // DP
        // for (int idx=n-1; idx>=0; idx--) {
        //     for (int canBuy=0; canBuy<2; canBuy++) {
        //         for (int cap=1; cap<=k; cap++) {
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
        // return dp[0][1][k];

        // Space-optimization --> T.C.:- O(N * 2 * k) S.C.:- O(2 * k)  
        int n = prices.length;
        
        // If k >= n/2 --> unlimited transactions
        if (k >= n / 2) {
            int profit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i-1]) {
                    profit += prices[i] - prices[i-1];
                }
            }
            return profit;
        }

        int[][] after = new int[2][k+1];

        // DP
        for (int idx=n-1; idx>=0; idx--) {
            int[][] curr = new int[2][k+1];
            for (int canBuy=0; canBuy<2; canBuy++) {
                for (int cap=1; cap<=k; cap++) {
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
        return after[1][k];
    }
}