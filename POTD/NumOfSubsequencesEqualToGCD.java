class Solution {

    private int MOD = 1_000_000_007;
    private int n;
    private int[][][] dp;

    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }

    private int solve(int[] nums, int idx, int seq1, int seq2) {
        if (idx == n) {
            boolean isNonEmpty = (seq1 != 0 && seq2 != 0);
            boolean gcdMatch = (seq1 == seq2);

            return (isNonEmpty && gcdMatch) ? 1 : 0;
        }

        if (dp[idx][seq1][seq2] != -1) {
            return dp[idx][seq1][seq2];
        } 

        int skip = solve(nums, idx+1, seq1, seq2);
        int take1 = solve(nums, idx+1, gcd(seq1, nums[idx]), seq2);
        int take2 = solve(nums, idx+1, seq1, gcd(seq2, nums[idx]));

        return dp[idx][seq1][seq2] = (((skip + take1) % MOD) + take2) % MOD;
    }
    
    
    public int subsequencePairCount(int[] nums) {
        // Memoization
        n = nums.length;
        
        // dp = new int[201][201][201];
        // for (int[][] row: dp) {
        //     for (int[] subRow: row) {
        //         Arrays.fill(subRow, -1);
        //     }
        // }

        // return solve(nums, 0, 0, 0);

        int maxVal = Integer.MIN_VALUE;
        for (int el: nums) {
            maxVal = Math.max(maxVal, el);
        }

        dp = new int[n+1][maxVal+1][maxVal+1];

        // base case
        for (int seq1=0; seq1<=maxVal; seq1++) {
            for (int seq2=0; seq2<=maxVal; seq2++) {
                boolean isNonEmpty = (seq1 != 0 && seq2 != 0);
                boolean gcdMatch = (seq1 == seq2);

                dp[n][seq1][seq2] = (isNonEmpty && gcdMatch) ? 1 : 0;
            }
        }

        // filling dp
        for (int idx=n-1; idx>=0; idx--) {
            for (int seq1=maxVal; seq1>=0; seq1--) {
                for (int seq2=maxVal; seq2>=0; seq2--) {

                    int skip = dp[idx+1][seq1][seq2];
                    int take1 = dp[idx+1][gcd(seq1, nums[idx])][seq2];
                    int take2 = dp[idx+1][seq1][gcd(seq2, nums[idx])];

                    dp[idx][seq1][seq2] = (((skip + take1) % MOD) + take2) % MOD;
                }
            }
        }

        return dp[0][0][0];
    }
}