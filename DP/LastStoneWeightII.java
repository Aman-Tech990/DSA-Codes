class Solution {
    // // Memoization --> T.C. = O(n * s) || S.C. = O(n * s) + O(n)
    // private int getMinWt(int idx, int cap, int[] stones, Integer[][] dp) {
    //     if (idx == 0) {
    //         if (stones[0] <= cap) {
    //             return stones[0];
    //         }
    //         return 0;
    //     }

    //     if (dp[idx][cap] != null) {
    //         return dp[idx][cap];
    //     }

    //     int skip = getMinWt(idx-1, cap, stones, dp);

    //     int take = 0;
    //     if (stones[idx] <= cap) {
    //         take = stones[idx] + getMinWt(idx-1, cap-stones[idx], stones, dp);
    //     }

    //     return dp[idx][cap] = Math.max(take, skip);
    // }

    public int lastStoneWeightII(int[] stones) {
    // // Memoization --> T.C. = O(n * s) || S.C. = O(n * s) + O(n)
    //     int n = stones.length;

    //     int sum = 0;
    //     for (int st: stones) {
    //         sum += st;
    //     }

    //     Integer[][] dp = new Integer[n][sum/2+1];

    //     int best = getMinWt(n-1, sum/2, stones, dp);

    //     return (sum - 2 * best);

    // // Tabulation --> T.C. = O(n * s) || S.C. = O(n * s)
    //     int n = stones.length;
    //     int sum = 0;

    //     for (int st: stones) {
    //         sum += st;
    //     }

    //     int[][] dp = new int[n][sum/2+1];

    //     for (int wt=stones[0]; wt<=sum/2; wt++) {
    //         dp[0][wt] = stones[0];
    //     }

    //     for (int i=1; i<n; i++) {
    //         for (int j=0; j<=sum/2; j++) {
    //             int pick = 0;
    //             if (stones[i] <= j) {
    //                 pick = stones[i] + dp[i-1][j - stones[i]];
    //             }
    //             int skip = dp[i-1][j];
    //             dp[i][j] = Math.max(pick, skip);
    //         }
    //     }

    //     return (sum - (2 * dp[n-1][sum/2]));

    // Space-optimized --> T.C. = O(n * s) || S.C. = O(s)
        int n = stones.length;
        int sum = 0;

        for (int st: stones) {
            sum += st;
        }

        int[] prev = new int[sum/2+1];

        for (int wt=stones[0]; wt<=sum/2; wt++) {
            prev[wt] = stones[0];
        }

        for (int i=1; i<n; i++) {
            int[] curr = new int[sum/2 + 1];
            for (int j=0; j<=sum/2; j++) {
                int pick = 0;
                if (stones[i] <= j) {
                    pick = stones[i] + prev[j - stones[i]];
                }
                int skip = prev[j];
                curr[j] = Math.max(pick, skip);
            }
            prev = curr;
        }

        return (sum - (2 * prev[sum/2]));
    }
}