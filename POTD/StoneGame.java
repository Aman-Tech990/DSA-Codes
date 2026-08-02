class Solution {

    private int solve(int i, int j, int[] piles, Integer[][] dp) {
        if (i > j) {
            return 0;
        }

        if (i == j) {
            return piles[i];
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int take_i = piles[i] + solve(i+1, j, piles, dp);
        int take_j = piles[j] + solve(i, j-1, piles, dp);

        return dp[i][j] = Math.max(take_i, take_j);
    }

    public boolean stoneGame(int[] piles) {
        int n = piles.length;

        Integer[][] dp = new Integer[n][n];
        return solve(0, n-1, piles, dp) >= 0;
    }
}