class Solution {
    // +++++++++++++++ DP Memoization APPROACH --> O(n^2) T.C. & O(N) + O(N) S.C. ++++++++++++++++++++
    private int solve(int rem, int[] dp) {
        if (rem <= 1) {
            return 1;
        }
        
        if (dp[rem] != -1) {
            return dp[rem];
        }
        
        int maxi = Integer.MIN_VALUE;
        for (int i=1; i<rem; i++) {
            maxi = Math.max(maxi, Math.max(i * (rem - i), i * solve(rem - i, dp)));
        }
        
        return dp[rem] = maxi;
    }
    
    private int getPow(int base, int pow) {
        if (pow == 0) {
            return 1;
        }
        
        int half = getPow(base, pow / 2);
        int halfSquare = half * half;
        
        if ((pow & 1) == 0) {
            return halfSquare;
        }
        
        return (base * halfSquare);
    }
    
    public int maxProduct(int n) {
        int[] dp = new int[n+1];
        // Arrays.fill(dp, -1);
        
        // return solve(n, dp);
    // // +++++++++++++++ DP Tabulation APPROACH --> O(n^2) T.C. & O(N) S.C. ++++++++++++++++++++
    //     dp[1] = 1;
        
    //     for (int rem=2; rem<=n; rem++) {
    //         maxi = Integer.MIN_VALUE;
    //         for (int i=1; i<rem; i++) {
    //             maxi = Math.max(maxi, Math.max(i * (rem - i), i * dp[rem - i]));
    //         }
    //         dp[rem] = maxi;
    //     }
        
    //     return dp[n];
    
    //  +++++++++++++++ Mathematical ALgorithm O(logn) T.C. & O(1) S.C. Approach +++++++++++++++
        if (n <= 3) {
            return n-1;
        }
        
        int a = n / 3;
        int b = n % 3;
        
        if (b == 0) {
            return getPow(3, a);
        } else if (b == 1) {
            return getPow(3, a-1) * 4;
        } else {
            return getPow(3, a) * 2;
        }
    }
}