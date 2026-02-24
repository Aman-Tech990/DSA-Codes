// User function Template for Java

class Solution {
    // Memoization
    // int getMax(int idx, int[] nums, int[] dp) {
    //     if (idx == 0) return nums[0];
    //     if (idx < 0) return 0;
        
    //     if (dp[idx] != -1) return dp[idx];
        
    //     int pick = nums[idx] + getMax(idx-2, nums, dp);
    //     int notPick = getMax(idx-1, nums, dp);
        
    //     return dp[idx] = Math.max(pick, notPick);
    // }
    
    int findMaxSum(int nums[]) {
        // code here
        // int n = nums.length;
        // int[] dp = new int[n];
        // Arrays.fill(dp, -1);
        // return getMax(n-1, nums, dp);
        
        // Tabulation
        // int n = nums.length;
        // int[] dp = new int[n];
        // int prev = nums[0];
        // for (int i=1; i<n; i++) {
        //     int pick = nums[i] + ((i>1) ? prev : 0);
        //     int notPick = prev;
        //     dp[i] = Math.max(pick, notPick);
        // }
        // return dp[n-1];
        
        // Spcae-Optimized
        int n = nums.length;
        int prev = nums[0], prev2 = 0;
        for (int i=1; i<n; i++) {
            int pick = nums[i] + prev2;
            int notPick = prev;
            int curr = Math.max(pick, notPick);
            prev2 = prev;
            prev = curr;
        }
        return prev;
    }
}