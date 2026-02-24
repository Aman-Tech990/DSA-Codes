class Solution {
    
    // Memoization
    // int getMin(int idx, int[] height, int[] dp) {
    //     if (idx == 0) return 0;
        
    //     if (dp[idx] != -1) return dp[idx];
        
    //     int left = getMin(idx-1, height, dp) + Math.abs(height[idx] - height[idx-1]);
    //     int right = Integer.MAX_VALUE;
    //     if (idx > 1) {
    //         right = getMin(idx-2, height, dp) + Math.abs(height[idx] - height[idx-2]);   
    //     }
        
    //     return dp[idx] = Math.min(left, right);
    // }
    
    int minCost(int[] height) {
        // code here
        int n = height.length;
        
        if (n==1) return 0;
        
        // Tabulation
        // int[] dp = new int[n];
        // dp[0] = 0;
        
        // for (int i=1; i<n; i++) {
        //     int ls = dp[i-1] + Math.abs(height[i] - height[i-1]);
        //     int rs = Integer.MAX_VALUE;
        //     if (i > 1) rs = dp[i-2] + Math.abs(height[i] - height[i-2]);
        //     dp[i] = Math.min(ls, rs);
        // }
        // return dp[n-1];
        
        // Space-optimized
        int prev2= 0;
        int prev = Math.abs(height[1] - height[0]);
        for (int i=2; i<n; i++) {
            int jump1 = prev + Math.abs(height[i] - height[i-1]);
            int jump2 = Integer.MAX_VALUE;
            if (i > 1) {
                jump2 = prev2 + Math.abs(height[i] - height[i-2]);
            }
            int curr = Math.min(jump1, jump2);
            prev2 = prev;
            prev = curr;
        }
        
        return prev;
    }
}