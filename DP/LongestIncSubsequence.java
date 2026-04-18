class Solution {
    // // Memoization --> T.C. :- O(n * n) S.C. :- O(n * n) + O(n)
    // private int getLength(int idx, int prevIdx, int n, int[] nums, int[][] dp) {
        
    //     if (idx == n) {
    //         return 0;
    //     }

    //     if (dp[idx][prevIdx+1] != -1) {
    //         return dp[idx][prevIdx+1];
    //     }

    //     int len = getLength(idx+1, prevIdx, n, nums, dp); 
    //     if (prevIdx == -1 || nums[idx] > nums[prevIdx]) {
    //         len = Math.max(len, 1 + getLength(idx+1, idx, n, nums, dp));
    //     }

    //     return dp[idx][prevIdx+1] = len;
    // }

    public int lengthOfLIS(int[] nums) {
        // int n = nums.length;
        // int[][] dp = new int[n][n+1];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }
        // return getLength(0, -1, n, nums, dp);

        // // Tabulation --> T.C. :- O(n * n) S.C. :- O(n * n)
        // int n = nums.length;
        // int[][] dp = new int[n+1][n+1];

        // for (int i=n-1; i>=0; i--) {
        //     for (int j=i; j>=-1; j--) {

        //         int notTake = dp[i+1][j+1];

        //         int take = 0;
        //         if (j == -1 || nums[i] > nums[j]) {
        //             take = 1 + dp[i+1][i+1];
        //         }

        //         dp[i][j+1] = Math.max(take, notTake);

        //     }
        // }
        
        // return dp[0][0];

        // Space-optimized --> T.C. :- O(n * n) S.C. :- O(n)
        int n = nums.length;
        int[] after = new int[n+1];

        for (int i=n-1; i>=0; i--) {
            int[] curr = new int[n+1];
            for (int j=i-1; j>=-1; j--) {

                int notTake = after[j+1];

                int take = 0;
                if (j == -1 || nums[i] > nums[j]) {
                    take = 1 + after[i+1];
                }

                curr[j+1] = Math.max(take, notTake);
                
            }
            after = curr;
        }
        
        return after[0];

    }
}