class Solution {
    // // Memoization --> T.C : O(n * n) S.C : O(n * n) + O(n)
    // private int getMax(int idx, int N, int[] price, int[][] dp) {
    //     if (idx == 0) {
    //         return (N * price[0]);
    //     }
        
    //     if (dp[idx][N] != (int)(-1e9)) {
    //         return dp[idx][N];
    //     }
        
    //     int notCut = getMax(idx-1, N, price, dp);
    //     int cut = (int)(-1e9);
    //     int rodLength = idx + 1;
    //     if (rodLength <= N) {
    //         cut = price[idx] + getMax(idx, N-rodLength, price, dp);
    //     }
    //     return dp[idx][N] = Math.max(cut, notCut);
    // }
    
    public int cutRod(int[] price) {
        // // Tabulation --> T.C : O(n * n) S.C : O(n * n)
        // int n = price.length;
        // int[][] dp = new int[n][n+1];
        
        // for (int j=0; j<=n; j++) {
        //     dp[0][j] = j * price[0];
        // }
        
        // for (int i=1; i<n; i++) {
        //     for (int N=0; N<=n; N++) {
        //         int notCut = dp[i-1][N];
        //         int cut = (int)(-1e9);
        //         int rodLength = i+1;
        //         if (rodLength <= N) {
        //             cut = price[i] + dp[i][N-rodLength];
        //         }
        //         dp[i][N] = Math.max(cut, notCut);
        //     }
        // }
        
        // return dp[n-1][n];
        
        // Space-optimized --> T.C : O(n * n) S.C : O(n)
        int n = price.length;
        int[] prev = new int[n+1];
        
        for (int j=0; j<=n; j++) {
            prev[j] = j * price[0];
        }
        
        // Using 1D-Array for more space optimization 
        for (int i=1; i<n; i++) {
            // int[] curr = new int[n+1];
            for (int N=0; N<=n; N++) {
                int notCut = prev[N];
                int cut = (int)(-1e9);
                int rodLength = i+1;
                if (rodLength <= N) {
                    cut = price[i] + prev[N-rodLength];
                }
                prev[N] = Math.max(cut, notCut);
            }
            // prev = curr;
        }
        
        return prev[n];
        
    }
}