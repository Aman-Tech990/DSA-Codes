class Solution {
    // // Memoization --> T.C : O(n*capacity), S.C : O(n * capacity) + O(capacity)
    // private int getMax(int idx, int W, int[] val, int[] wt, int[][] dp) {
    //     if (idx == 0) {
    //         return (int)(W / wt[idx]) * val[idx];
    //     }
        
    //     if (dp[idx][W] != (int)(-1e9)) {
    //         return dp[idx][W];
    //     }
        
    //     int notTake = getMax(idx-1, W, val, wt, dp);
    //     int take = Integer.MIN_VALUE;
    //     if (wt[idx] <= W) {
    //         take = val[idx] + getMax(idx, W-wt[idx], val, wt, dp);
    //     }
        
    //     return dp[idx][W] = Math.max(take, notTake);
    // }
    
    public int knapSack(int val[], int wt[], int capacity) {
        // // Tabulation --> T.C : O(n*capacity), S.C : O(n * capacity)
        // int n = val.length;
        // int[][] dp = new int[n][capacity+1];
        
        // for (int j=0; j<=capacity; j++) {
        //     dp[0][j] = (int)(j/wt[0]) * val[0];
        // }
        
        // for (int i=1; i<n; i++) {
        //     for (int j=0; j<=capacity; j++) {
        //         int notTake = dp[i-1][j];
        //         int take = Integer.MIN_VALUE;
        //         if (wt[i] <= j) {
        //             take = val[i] + dp[i][j-wt[i]];
        //         }
        //         dp[i][j] = Math.max(take, notTake);
        //     }
        // }
        
        // return dp[n-1][capacity];
        
        // Space-optimized --> T.C : O(n*capacity), S.C : O(capacity)
        int n = val.length;
        int[] prev = new int[capacity+1];
        
        for (int j=0; j<=capacity; j++) {
            prev[j] = (int)(j/wt[0]) * val[0];
        }
        
        // Using only 1-D Array
        for (int i=1; i<n; i++) {
            // int[] curr = new int[capacity+1];
            for (int j=0; j<=capacity; j++) {
                int notTake = prev[j];
                int take = Integer.MIN_VALUE;
                if (wt[i] <= j) {
                    take = val[i] + prev[j-wt[i]];
                }
                prev[j] = Math.max(take, notTake);
            }
            // prev = curr;
        }
        
        return prev[capacity];
    }
}