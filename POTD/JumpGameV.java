class Solution {

    private int solve(int i, int d, int[] arr, int n, int[] dp) {
        if (dp[i] != (int)(1e9)) return dp[i];
        int res = 1;

        // Left Part
        for (int j=i-1; j>=Math.max(0, i-d); j--) {
            if (arr[j] >= arr[i]) break;
            res = Math.max(res, 1 + solve(j, d, arr, n, dp));
        }

        // Right Part
        for (int j=i+1; j<=Math.min(n-1, i+d); j++) {
            if (arr[j] >= arr[i]) break;
            res = Math.max(res, 1 + solve(j, d, arr, n, dp));
        }

        return dp[i] = res;
    }

    public int maxJumps(int[] arr, int d) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, (int)(1e9));

        int res = 1;
        for (int i=0; i<n; i++) {
            res = Math.max(res, solve(i, d, arr, n, dp));
        }

        return res;
    }
}