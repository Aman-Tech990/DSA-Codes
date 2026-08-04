class Solution {
    
    int n;
    Integer[][][] dp;

    private int solve(int[] piles, int person, int i, int M) {
        if (i >= n) {
            return 0;
        }

        if (dp[person][i][M] != null) {
            return dp[person][i][M];
        }

        int stones = 0;
        int result = (person == 1) ? -1 : Integer.MAX_VALUE;

        for (int x=1; x<=Math.min(2*M, n-i); x++) {
            stones += piles[i+x-1];

            if (person == 1) { // Alice
                result = Math.max(result, stones + solve(piles, 0, i+x, Math.max(x,M)));
            } else { // Bob
                result = Math.min(result, solve(piles, 1, i+x, Math.max(x, M)));
            }
        }

        return dp[person][i][M] = result;
    }

    public int stoneGameII(int[] piles) {
        n = piles.length;
        dp = new Integer[2][n+1][n+1];
        return solve(piles, 1, 0, 1);
    }
}