class Solution {
    // // Memoized code --> O(n^2) + O(n)
    // private int solve(int i, int[] nums, int n, int target, int[] dp) {
    // if (i == n-1) {
    // return 0;
    // }

    // if (dp[i] != Integer.MIN_VALUE) {
    // return dp[i];
    // }

    // int res = Integer.MIN_VALUE;
    // for (int j=i+1; j<n; j++) {
    // if (Math.abs((long)nums[j] - nums[i]) <= target) {
    // int next = solve(j, nums, n, target, dp);

    // if (next != Integer.MIN_VALUE) {
    // res = Math.max(res, 1 + next);
    // }
    // }
    // }

    // return dp[i] = res;
    // }

    public int maximumJumps(int[] nums, int target) {
        // Tabulation --> O(n^2)
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[n - 1] = 0;

        for (int i = n - 2; i >= 0; i--) {
            int res = Integer.MIN_VALUE;
            for (int j = i + 1; j < n; j++) {
                if (Math.abs((long) nums[j] - nums[i]) <= target) {
                    int next = dp[j];

                    if (next != Integer.MIN_VALUE) {
                        res = Math.max(res, 1 + next);
                    }
                }

                dp[i] = res;
            }
        }

        return dp[0] == Integer.MIN_VALUE ? -1 : dp[0];
    }
}