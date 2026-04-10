class Solution {
    // // Memoization --> T.C. : O(n*sum), S.C. : O(n*sum) + O(sum)
    // private int getMin(int idx, int n, int[] coins, int sum, int[][] dp) {
    //     if (idx == 0) {
    //         if (sum % coins[idx] == 0) return sum / coins[idx];
    //         else return (int)(1e9);
    //     }
        
    //     if (dp[idx][sum] != (int)(1e9)) {
    //         return dp[idx][sum];
    //     }
        
    //     int notTake = getMin(idx-1, n, coins, sum, dp);
    //     int take = (int)(1e9);
    //     if (coins[idx] <= sum) {
    //         take = 1 + getMin(idx, n, coins, sum-coins[idx], dp);
    //     }
        
    //     return dp[idx][sum] = Math.min(take, notTake);
    // }

    public int minCoins(int coins[], int sum) {
        // // Tabulation --> T.C. : O(n*sum), S.C. : O(n*sum) 
        // int n = coins.length;
        // int[][] dp = new int[n][sum+1];
        
        // for (int j = 0; j <= sum; j++) {
        //     if (j % coins[0] == 0) {
        //         dp[0][j] = j / coins[0];
        //     } else {
        //         dp[0][j] = (int)(1e9);
        //     }
        // }
        
        // for (int i=1; i<n; i++) {
        //     for (int j=0; j <= sum; j++) {
        //         int notTake = dp[i-1][j];
        //         int take = (int)(1e9);
        //         if (coins[i] <= j) {
        //             take = 1 + dp[i][j-coins[i]];
        //         }
        //         dp[i][j] = Math.min(take, notTake);
        //     }
        // }
        
        // return dp[n-1][sum] >= (int)(1e9) ? -1 : dp[n-1][sum];
        
        // Space-optimized --> T.C. : O(n*sum), S.C. : O(sum)
        int n = coins.length;
        int[] prev = new int[sum+1];
        
        for (int j = 0; j <= sum; j++) {
            if (j % coins[0] == 0) {
                prev[j] = j / coins[0];
            } else {
                prev[j] = (int)(1e9);
            }
        }
        
        for (int i=1; i<n; i++) {
            int[] curr = new int[sum+1];
            for (int j=0; j <= sum; j++) {
                int notTake = prev[j];
                int take = (int)(1e9);
                if (coins[i] <= j) {
                    take = 1 + curr[j-coins[i]];
                }
                curr[j] = Math.min(take, notTake);
            }
            prev = curr;
        }
        
        return prev[sum] >= (int)(1e9) ? -1 : prev[sum];
    }
}