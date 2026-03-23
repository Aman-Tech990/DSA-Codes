class Solution {
    // // Memoization
    // static Boolean solve(int idx, int[] arr, int sum, int[][] dp) {
    //     if (sum == 0) return true;
    //     if (idx == 0) return arr[0] == sum;
        
    //     if (dp[idx][sum] != -1) return dp[idx][sum] == 1 ? true : false;
        
    //     boolean notTake = solve(idx-1, arr, sum, dp);
    //     boolean take = false;
    //     if (arr[idx] <= sum) take = solve(idx-1, arr, sum-arr[idx], dp);
        
    //     boolean ans = take || notTake;
    //     dp[idx][sum] = ans == true ? 1 : 0;
    //     return ans;
    // }

    static Boolean isSubsetSum(int arr[], int sum) {
        // // Memoization
        // int n = arr.length;
        // int[][] dp = new int[n][sum+1];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }
        // return solve(n-1, arr, sum, dp);
        
        
        // // Tabulation
        // int n = arr.length;
        
        // boolean[][] dp = new boolean[n][sum+1];
        // for (int i=0; i<n; i++) dp[i][0] = true;
        // if (arr[0] <= sum) dp[0][arr[0]] = true;
        
        // for(int idx=1; idx<n; idx++) {
        //     for (int tar=1; tar<=sum; tar++) {
        //         boolean notTake = dp[idx-1][tar];
        //         boolean take = false;
        //         if (arr[idx] <= tar) take = dp[idx-1][tar-arr[idx]];
        //         dp[idx][tar] = take || notTake;
        //     }
        // } 
        // return dp[n-1][sum];
        
        
        // Space optimized
        int n = arr.length;
        boolean[] prev = new boolean[sum+1];

        prev[0] = true;
        if (arr[0] <= sum) prev[arr[0]] = true;
        
        for(int idx=1; idx<n; idx++) {
            
            boolean[] curr = new boolean[sum+1];
            curr[0] = true;
            
            for (int tar=1; tar<=sum; tar++) {
                boolean notTake = prev[tar];
                boolean take = false;
                if(arr[idx] <= tar) take = prev[tar-arr[idx]];
                curr[tar] = take || notTake;
            }
           
            prev = curr;
        }
        
        return prev[sum];
    
        
    }
}