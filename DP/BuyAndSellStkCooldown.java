class Solution {
    // // Memoization --> T.C. :- O(N * 2) S.C. :- O(N * 2) + O(N)
    // private int getMax(int idx, int canBuy, int n, int[] prices, int[][] dp) {
    //     if (idx >= n) return 0;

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
    //             prices[idx] + getMax(idx+2, 1, n, prices, dp),
    //             0 + getMax(idx+1, 0, n, prices, dp)
    //         );
    //     }

    //     return dp[idx][canBuy] = profit;

    // }

    public int maxProfit(int[] prices) {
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
        //             int val = (idx + 2 < n) ? dp[idx+2][1] : 0; 
        //             profit = Math.max(
        //                 prices[idx] + val,
        //                 0 + dp[idx+1][0]
        //             );
        //         }
        //         dp[idx][canBuy] = profit;
        //     }
        // }
        // return dp[0][1];

        // Space-optmized --> T.C. :- O(N * 2) S.C. :- O(2) + O(2)
        int n = prices.length;
        int[] after2 = new int[2];
        int[] after1 = new int[2];

        for (int idx=n-1; idx>=0; idx--) {
            int[] curr = new int[2];
            for (int canBuy=0; canBuy<=1; canBuy++) {
                
                curr[1] = Math.max(
                    -prices[idx] + after1[0],
                    0 + after1[1]
                );

                curr[0] = Math.max(
                    prices[idx] + after2[1],
                    0 + after1[0]
                );
            }
            
            after2 = after1;
            after1 = curr;
        
        }
        
        return after1[1];
    
    }
}