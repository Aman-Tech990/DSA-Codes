class Solution {

    private int solve(int i, int j, int[] nums, Integer[][] dp) {
        if (i > j) {
            return 0;
        }

        if (i == j) {
            return nums[i];
        }   

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        // int take_i = nums[i] - solve(i+1, j, nums, dp); 
        // int take_j = nums[j] - solve(i, j-1, nums, dp); 

        int take_i = nums[i] + Math.min((solve(i+2, j, nums, dp)), solve(i+1, j-1, nums, dp));
        int take_j = nums[j] + Math.min((solve(i+1, j-1, nums, dp)), solve(i, j-2, nums, dp));

        return dp[i][j] = Math.max(take_i, take_j);
    }

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length, total = 0;
        for (int x: nums) {
            total += x;
        }

        Integer[][] dp = new Integer[n][n];

        // return solve(0, n-1, nums, dp) >= 0;

        int player1Score = solve(0, n-1, nums, dp);
        int player2Score = total - player1Score;

        return player1Score >= player2Score;
    }
}