class Solution {
    
    // // Memoization --> T.C. :- O(n*n) + O(n) S.C :- O(n*n) + O(n)
    // private static int getMCM(int i, int j, int[] arr, int[][] dp) {
        
    //     if (i == j) return 0;
        
    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }
        
    //     int mini = Integer.MAX_VALUE;
    //     for (int k=i; k<j; k++) {
    //         int steps = (arr[i-1] * arr[k] * arr[j]) + getMCM(i, k, arr, dp) + getMCM(k+1, j, arr, dp);
    //         mini = Math.min(mini, steps);
    //     }
        
    //     return dp[i][j] = mini;
    // } 
    
    static int matrixMultiplication(int arr[]) {
        // Tabulation --> T.C. :- O(n*n) + O(n) S.C :- O(n*n) 
        int n = arr.length;
        int[][] dp = new int[n][n];
        
        // Base Case 
        for (int i=0; i<n; i++) {
            dp[i][i] = 0; 
        }
        
        // DP
        for (int i=n-1; i>=1; i--) {
            for (int j=i+1; j<=n-1; j++) {
                int mini = Integer.MAX_VALUE;
                for (int k=i; k<j; k++) {
                    int steps = (arr[i-1] * arr[k] * arr[j]) + dp[i][k] + dp[k+1][j];
                    mini = Math.min(mini, steps);
                }
                dp[i][j] = mini;
            }
        }
        
        // Answer
        return dp[1][n-1];
    }
}