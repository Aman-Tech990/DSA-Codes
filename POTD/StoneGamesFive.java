class Solution {
    // Memo --> O(n^3)
    private int solve(int l, int r, int[] cumSum, int[][] dp) {
        if (l >= r) {
            return 0;
        }

        if (dp[l][r] != -1) {
            return dp[l][r];
        }

        int score = 0;
        for (int mid=l; mid<=r-1; mid++) {
            int leftSum = cumSum[mid] - (l > 0 ? cumSum[l-1] : 0);
            int rightSum = cumSum[r] - cumSum[mid];

            if (leftSum > rightSum) {
                score = Math.max(score, rightSum + solve(mid+1, r, cumSum, dp));
            } else if (rightSum > leftSum) {
                score = Math.max(score, leftSum + solve(l, mid, cumSum, dp));
            } else {
                score = Math.max(score, Math.max(
                    leftSum + solve(l, mid, cumSum, dp),
                    rightSum + solve(mid+1, r, cumSum, dp)
                ));
            }
        }

        return dp[l][r] = score;
    }

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        int[] cumSum = new int[n];
        cumSum[0] = stoneValue[0];
        
        for (int i=1; i<n; i++) {
            cumSum[i] = cumSum[i-1] + stoneValue[i];
        }

        int[][] dp = new int[n][n];
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }

        // return solve(0, n-1, cumSum, dp);

        for (int l=n-1; l>=0; l--) {
            for (int r=l+1; r<n; r++) {
                int score = 0;
                for (int mid=l; mid<=r-1; mid++) {
                    int leftSum = cumSum[mid] - (l > 0 ? cumSum[l-1] : 0);
                    int rightSum = cumSum[r] - cumSum[mid];

                    if (leftSum > rightSum) {
                        score = Math.max(score, rightSum + dp[mid+1][r]);
                    } else if (rightSum > leftSum) {
                        score = Math.max(score, leftSum + dp[l][mid]);
                    } else {
                        score = Math.max(score, Math.max(
                            leftSum + dp[l][mid],
                            rightSum + dp[mid+1][r]
                        ));
                    }
                }
                dp[l][r] = score;
            }
        }

        return dp[0][n-1];
    }
}