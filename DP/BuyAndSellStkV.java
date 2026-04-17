class Solution {
    // // Memoization --> T.C. :- O(N * K * 3) S.C. :- O(N * K * 3) + O(N)
    // private long getMax(int idx, int k, int state, int[] prices, long[][][] dp) {
    //     int n = prices.length;

    //     if (idx == n) {
    //         if (state == 0) return 0;
    //         return Long.MIN_VALUE;
    //     }

    //     if (k == 0) {
    //         if (state == 0) return 0;
    //         return Long.MIN_VALUE;
    //     }

    //     if (dp[idx][k][state] != Long.MIN_VALUE) {
    //         return dp[idx][k][state];
    //     }

    //     long dontTake = getMax(idx + 1, k, state, prices, dp);

    //     long take = Long.MIN_VALUE;

    //     if (state == 0) {
    //         long buy = getMax(idx + 1, k, 1, prices, dp);
    //         if (buy != Long.MIN_VALUE) {
    //             take = Math.max(take, -prices[idx] + buy);
    //         }

    //         long shortSell = getMax(idx + 1, k, 2, prices, dp);
    //         if (shortSell != Long.MIN_VALUE) {
    //             take = Math.max(take, prices[idx] + shortSell);
    //         }
    //     } 
    //     else if (state == 1) {
    //         long sell = getMax(idx + 1, k - 1, 0, prices, dp);
    //         if (sell != Long.MIN_VALUE) {
    //             take = prices[idx] + sell;
    //         }
    //     } 
    //     else {
    //         long buyBack = getMax(idx + 1, k - 1, 0, prices, dp);
    //         if (buyBack != Long.MIN_VALUE) {
    //             take = -prices[idx] + buyBack;
    //         }
    //     }

    //     long profit = Math.max(dontTake, take);

    //     return dp[idx][k][state] = profit;
    // }

    public long maximumProfit(int[] prices, int k) {
        // int n = prices.length;

        // long[][][] dp = new long[n][k + 1][3];

        // for (long[][] row : dp) {
        //     for (long[] subRow : row) {
        //         Arrays.fill(subRow, Long.MIN_VALUE);
        //     }
        // }

        // return getMax(0, k, 0, prices, dp);


        // Tabulation --> T.C. :- O(N * K * 3) S.C. :- O(N * K * 3)
        int n = prices.length;

        long[][][] dp = new long[n+1][k + 1][3];

        // DP Initialization
        for (int i = 0; i <= n; i++) {
            for (int cap = 0; cap <= k; cap++) {
                Arrays.fill(dp[i][cap], Long.MIN_VALUE);
            }
        }

        // Base Case
        for (int cap = 0; cap <= k; cap++) {
            dp[n][cap][0] = 0;
        }

        // DP
        for (int i=n-1; i>=0; i--) {
            for (int cap=0; cap<=k; cap++) {
                
                // Skip Case
                long dontTake = dp[i+1][cap][0];
                long best = dontTake; 

                // State-0 : Buy or ShortSell
                if (cap > 0) {
                     // Buy
                    if (dp[i + 1][cap][1] != Long.MIN_VALUE) {
                        best = Math.max(best, -prices[i] + dp[i + 1][cap][1]);
                    }

                    // Short sell
                    if (dp[i + 1][cap][2] != Long.MIN_VALUE) {
                        best = Math.max(best, prices[i] + dp[i + 1][cap][2]);
                    }
                }

                dp[i][cap][0] = best;

                // -------- STATE 1 (holding stock) --------
                dp[i][cap][1] = dp[i+1][cap][1]; // skip

                if (cap > 0 && dp[i+1][cap-1][0] != Long.MIN_VALUE) {
                    dp[i][cap][1] = Math.max(
                        dp[i][cap][1],
                        prices[i] + dp[i+1][cap-1][0]
                    );
                }

                // -------- STATE 2 (short position) --------
                dp[i][cap][2] = dp[i+1][cap][2]; // skip

                if (cap > 0 && dp[i+1][cap-1][0] != Long.MIN_VALUE) {
                    dp[i][cap][2] = Math.max(
                        dp[i][cap][2],
                        -prices[i] + dp[i+1][cap-1][0]
                    );
                }
            }
        }

        return dp[0][k][0];

    }
}