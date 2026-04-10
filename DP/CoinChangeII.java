class Solution {
    // // Memoization --> T.C : O(n * amount) S.C. : O(n * amount) + O(amount)
    // private int getComb(int idx, int[] coins, int amount, int[][] dp) {
    //     if (amount == 0) {
    //         return 1;
    //     }

    //     if (idx == 0) {
    //         return (amount % coins[idx] == 0) ? 1 : 0;  
    //     }

    //     if (dp[idx][amount] != (int)(1e9)) {
    //         return dp[idx][amount];
    //     } 

    //     int notTake = getComb(idx-1, coins, amount, dp);
    //     int take = 0;
    //     if (coins[idx] <= amount) {
    //         take = getComb(idx, coins, amount-coins[idx], dp);
    //     }

    //     return dp[idx][amount] = take + notTake;
    // }

    public int change(int amount, int[] coins) {
        // // Tabulation --> T.C : O(n * amount) S.C. : O(n * amount)
        // int n = coins.length;
        // int[][] dp = new int[n][amount+1];
        
        // for (int i=0; i<=amount; i++) {
        //     dp[0][i] = (i % coins[0] == 0) ? 1 : 0;
        // }

        // for (int i=1; i<n; i++) {
        //     for (int j=0; j<=amount; j++) {
        //         int notTake = dp[i-1][j];
        //         int take = 0;
        //         if (coins[i] <= j) {
        //             take = dp[i][j-coins[i]];
        //         }
        //         dp[i][j] = take + notTake;
        //     }
        // }
        
        // return dp[n-1][amount];

        // Space-optimized --> T.C : O(n*amount) S.C : O(amount)
        int n = coins.length;
        int[] prev = new int[amount+1];
        
        for (int i=0; i<=amount; i++) {
            prev[i] = (i % coins[0] == 0) ? 1 : 0;
        }

        for (int i=1; i<n; i++) {
            int[] curr = new int[amount+1];
            for (int j=0; j<=amount; j++) {
                int notTake = prev[j];
                int take = 0;
                if (coins[i] <= j) {
                    take = curr[j-coins[i]];
                }
                curr[j] = take + notTake;
            }
            prev = curr;
        }
        
        return prev[amount];

    }   
}