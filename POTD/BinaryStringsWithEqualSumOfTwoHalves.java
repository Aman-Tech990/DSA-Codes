class Solution {
    
    private final int MOD = 1_000_000_007;
    
    private long power(int base, int expo) {
        if (expo == 0) {
            return 1;
        }
        
        long half = power(base, expo / 2);
        
        long ans = (half * half) % MOD;
        
        if ((expo & 1) == 1) {
            ans = (ans * base) % MOD;
        }
        
        return ans;
    }
    
    public int computeValue(int n) {
        long ans = 1;
        
        for (int i=1; i<=n; i++) {
            ans = (ans * (2 * n - i + 1)) % MOD;  
            ans = (ans * power(i, MOD - 2)) % MOD;  
        }
        
        return (int) ans;
    }
}