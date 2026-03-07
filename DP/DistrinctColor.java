class Solution {

    // Memoization
    // private static long minCost(int i, int color, int n,
    //                             int[] r, int[] g, int[] b,
    //                             long[][] dp) {

    //     if (i == n) return 0;

    //     if (dp[i][color] != -1)
    //         return dp[i][color];

    //     long cost = 0;

    //     if (color == 0){
    //         cost = r[i] + Math.min(
    //                 minCost(i+1,1,n,r,g,b,dp),
    //                 minCost(i+1,2,n,r,g,b,dp)
    //         );
    //     }
    //     else if (color == 1) {
    //         cost = g[i] + Math.min(
    //                 minCost(i+1,0,n,r,g,b,dp),
    //                 minCost(i+1,2,n,r,g,b,dp)
    //         );
    //     }
    //     else {
    //         cost = b[i] + Math.min(
    //                 minCost(i+1,0,n,r,g,b,dp),
    //                 minCost(i+1,1,n,r,g,b,dp)
    //         );
    //     }

    //     return dp[i][color] = cost;
    // }

    public static long distinctColoring(int n, int[] r, int[] g, int[] b) {

        long[][] dp = new long[n][3];

        // for (long[] row : dp)
        //     Arrays.fill(row, -1);

        // return Math.min(
        //         minCost(0,0,n,r,g,b,dp),
        //         Math.min(
        //                 minCost(0,1,n,r,g,b,dp),
        //                 minCost(0,2,n,r,g,b,dp)
        //         )
        // );
        
        
        // Tabulation
        dp[0][0] = r[0];
        dp[0][1] = g[0];
        dp[0][2] = b[0];
        
        for (int i=1; i<n; i++) {
            dp[i][0] = r[i] + Math.min(dp[i-1][1], dp[i-1][2]);
            dp[i][1] = g[i] + Math.min(dp[i-1][0], dp[i-1][2]);
            dp[i][2] = b[i] + Math.min(dp[i-1][0], dp[i-1][1]);
        }
        
        return Math.min(dp[n-1][0], Math.min(dp[n-1][1], dp[n-1][2]));
    }
}