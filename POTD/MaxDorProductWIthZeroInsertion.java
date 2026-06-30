class Solution {
    int n, m;
    int[] a, b;
    Integer[][] dp;
    
    private int solve(int idx, int k) {
        if (idx == m) {
            return 0;
        }
        
        if (dp[idx][k] != null) {
            return dp[idx][k];
        }
        
        int case1 = 0;
        if (k < n-m) {
            case1 = solve(idx, k+1);
        }
        int case2 = a[idx + k] * b[idx] + solve(idx+1, k);
        
        return dp[idx][k] = Math.max(case1, case2);
    }
    
    public int maxDotProduct(int[] a, int[] b) {
        this.n = a.length;
        this.m = b.length;
        this.a = a;
        this.b = b;
        dp = new Integer[m][n-m+1];
        return solve(0,0);
    }
} 