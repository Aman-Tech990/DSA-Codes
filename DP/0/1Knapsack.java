class Solution {
    // // Memoization --> O(2^n)
    // private int getMax(int idx, int n, int[] val, int[] wt, int W, int[][] dp) {
    //     if (idx == n-1) {
    //         if (wt[idx] <= W) return val[idx];
    //         else return 0;
    //     }
        
    //     if (dp[idx][W] != Integer.MIN_VALUE) {
    //         return dp[idx][W];
    //     } 
        
    //     int notTake = getMax(idx+1, n, val, wt, W, dp);
    //     int take = Integer.MIN_VALUE;
    //     if (wt[idx] <= W) {
    //         take = val[idx] + getMax(idx+1, n, val, wt, W-wt[idx], dp);
    //     }
        
    //     return dp[idx][W] = Math.max(take, notTake);
    // }
    
    public int knapsack(int W, int val[], int wt[]) {
        // Tabulation --> O(n*W)
        // int n = wt.length;
        // int[][] dp = new int[n+1][W+1];
    
        // for (int i=n-1; i>=0; i--) {
        //     for (int j=0; j<=W; j++) {
        //         int notTake = dp[i+1][j];
        //         int take = Integer.MIN_VALUE;
        //         if (wt[i] <= j) {
        //             take = val[i] + dp[i+1][j-wt[i]];
        //         }
        //         dp[i][j] = Math.max(take, notTake);
        //     }
        // }
    
        // return dp[0][W];
        
        // Space-optimized
        int n = wt.length;
        int[] prev = new int[W+1];
    
        for (int i=n-1; i>=0; i--) {
            // int[] curr = new int[W+1];
            for (int j = W; j >= 0; j--) {
                int notTake = prev[j];
                int take = Integer.MIN_VALUE;
                if (wt[i] <= j) {
                    take = val[i] + prev[j-wt[i]];
                }
                prev[j] = Math.max(take, notTake);
            }
            // prev = curr;
        }
    
        return prev[W];
        
    }
}
