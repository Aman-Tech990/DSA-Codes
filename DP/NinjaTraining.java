class Solution {
    // Memoization
    // private int getMax(int day, int last, int[][] mat, int[][] dp) {
    // if (day == 0) {
    // int maxi = 0;
    // for (int i=0; i<3; i++) {
    // if (i != last) {
    // maxi = Math.max(maxi, mat[0][i]);
    // }
    // }
    // return maxi;
    // }

    // if (dp[day][last] != -1) {
    // return dp[day][last];
    // }

    // int maxi = 0;
    // for (int i=0; i<3; i++) {
    // if (i != last) {
    // maxi = Math.max(maxi, mat[day][i] + getMax(day-1, i, mat, dp));
    // }
    // }

    // return dp[day][last] = maxi;
    // }

    public int maximumPoints(int mat[][]) {
        // code here
        // int n = mat.length;
        // int[][] dp = new int[n][4];
        // for (int[] row: dp) {
        // Arrays.fill(row, -1);
        // }
        // return getMax(n-1, 3, mat, dp);

        // Tabulation
        // int n = mat.length;
        // int[][] dp = new int[n][4];

        // dp[0][0] = Math.max(mat[0][1], mat[0][2]);
        // dp[0][1] = Math.max(mat[0][0], mat[0][2]);
        // dp[0][2] = Math.max(mat[0][0], mat[0][1]);
        // dp[0][3] = Math.max(mat[0][0], Math.max(mat[0][1], mat[0][2]));

        // for (int day=1; day<n; day++) {
        // for (int last=0; last<4; last++) {

        // dp[day][last] = 0;

        // for (int task=0; task<3; task++) {
        // if (last != task) {
        // int point = mat[day][task] + dp[day-1][task];
        // dp[day][last] = Math.max(dp[day][last], point);
        // }
        // }
        // }
        // }
        // return dp[n-1][3];

        // Space-optimized
        int n = mat.length;
        int[] prev = new int[4];

        prev[0] = Math.max(mat[0][1], mat[0][2]);
        prev[1] = Math.max(mat[0][0], mat[0][2]);
        prev[2] = Math.max(mat[0][0], mat[0][1]);
        prev[3] = Math.max(mat[0][0], Math.max(mat[0][1], mat[0][2]));

        for (int day = 1; day < n; day++) {
            int[] temp = new int[4];
            for (int last = 0; last < 4; last++) {
                temp[last] = 0;
                for (int task = 0; task < 3; task++) {
                    if (last != task) {
                        temp[last] = Math.max(temp[last], mat[day][task] + prev[task]);
                    }
                }
            }
            prev = temp;
        }
        return prev[3];
    }
}