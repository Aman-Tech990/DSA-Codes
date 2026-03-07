class Solution {
    // Memoization --> Would give TLE
    // private int getMin(List<List<Integer>> triangle, int[][] dp, int row, int col, int n) {
    //     if (row == n-1) {
    //         return triangle.get(row).get(col);
    //     }

    //     if (dp[row][col] != -1) {
    //         return dp[row][col];
    //     }

    //     int down = getMin(triangle, dp, row+1, col, n);
    //     int diag = getMin(triangle, dp, row+1, col+1, n);

    //     return dp[row][col] = triangle.get(row).get(col) + Math.min(down, diag);
    // }

    public int minimumTotal(List<List<Integer>> triangle) {
        // Normal Recusrion --> TLE for sure
        // int n = triangle.size();
        // int[][] dp = new int[n][n];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }
        // return getMin(triangle, dp, 0, 0, n);


        // Tabulation --> O(n*n) TC & SC Both
        // int n = triangle.size();
        // int[][] dp = new int[n][n];

        // for (int j=0; j<n; j++) {
        //     dp[n-1][j] = triangle.get(n-1).get(j);
        // }

        // for (int i = n-2; i >= 0; i--) {
        //     for (int j = i; j >= 0; j--) {
        //         int dn = dp[i+1][j];
        //         int dg = dp[i+1][j+1];
        //         dp[i][j] = triangle.get(i).get(j) + Math.min(dn, dg);
        //     }
        // }

        // return dp[0][0];

        // Space-optimized ---> O(N) Space Complexity
        int n = triangle.size();
        int[] prev = new int[n];

        for (int j=0; j<n; j++) {
            prev[j] = triangle.get(n-1).get(j);
        }

        for (int i=n-2; i >= 0; i--) {
            int curr[] = new int[n];
            for (int j=i; j >= 0; j--) {
                int dn = prev[j];
                int dg = prev[j+1];
                curr[j] = triangle.get(i).get(j) + Math.min(dn, dg);
            }
            prev = curr;
        }
        return prev[0]; 
    }
}