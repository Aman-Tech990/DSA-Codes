class Solution {

    int MOD = 1_000_000_007;

    // Memoization
    // private int solve(int zerosLeft, int onesLeft, int last, int limit, int[][][] dp) {
    //     if (zerosLeft == 0 && onesLeft == 0) {
    //         return 1;
    //     }

    //     if (dp[zerosLeft][onesLeft][last] != -1) {
    //         return dp[zerosLeft][onesLeft][last];
    //     }

    //     int result = 0;

    //     // Explore 0's
    //     if (last == 1) {
    //         for (int len=1; len <= Math.min(zerosLeft, limit); len++) {
    //             result = (result + solve(zerosLeft - len, onesLeft, 0, limit, dp)) % MOD;
    //         }
    //     }

    //     // Explore 1's
    //     else {
    //         for (int len=1; len <= Math.min(onesLeft, limit); len++) {
    //             result = (result + solve(zerosLeft, onesLeft - len, 1, limit, dp)) % MOD;
    //         }           
    //     }

    //     return dp[zerosLeft][onesLeft][last] = result;

    // }

    public int numberOfStableArrays(int zero, int one, int limit) {

        int[][][] dp = new int[201][201][2];

        // for (int[][] row: dp) {
        //     for (int[] subrow: row) {
        //         Arrays.fill(subrow, -1);
        //     }
        // }

        // int startWithOne = solve(zero, one, 1, limit, dp);
        // int startWithZero = solve(zero, one, 0, limit, dp);
        // return (startWithOne + startWithZero) % MOD;

        // Tabulation
        dp[0][0][0] = 1;
        dp[0][0][1] = 1;

        for (int zeroLeft = 0; zeroLeft <= zero; zeroLeft++) {
            for (int oneLeft = 0; oneLeft <= one; oneLeft++) {
                if (zeroLeft == 0 && oneLeft == 0) {
                    continue;
                }

                // Last = 1 --> Explore 0's
                int res = 0;
                for (int len=1; len<=Math.min(zeroLeft, limit); len++) {
                    res = (res + dp[zeroLeft-len][oneLeft][0]) % MOD;
                }
                dp[zeroLeft][oneLeft][1] = res;

                // Last = 0 --> Explore 1's
                res = 0;
                for (int len=1; len<=Math.min(oneLeft, limit); len++) {
                    res = (res + dp[zeroLeft][oneLeft-len][1]) % MOD;
                }
                dp[zeroLeft][oneLeft][0] = res;
            }
        }

        return (dp[zero][one][0] + dp[zero][one][1]) % MOD;
    }
}