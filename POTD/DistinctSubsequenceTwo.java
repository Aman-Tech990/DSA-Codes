class Solution {

    private static final int MOD = 1_000_000_007;
    private int[] lastSeen;
    private int[] prev;
    private int[] dp;

    private int solve(int n) {
        if (n == 0) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int total = (2 * solve(n - 1)) % MOD;

        if (prev[n] != 0) {
            int duplicates = solve(prev[n] - 1);
            total = (total - duplicates + MOD) % MOD;
        }

        return dp[n] = total;
    }

    public int distinctSubseqII(String s) {
        int n = s.length();

        lastSeen = new int[26];
        prev = new int[n + 1];
        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        for (int i = 1; i <= n; i++) {
            int idx = s.charAt(i - 1) - 'a';
            prev[i] = lastSeen[idx];
            lastSeen[idx] = i;
        }

        return (solve(n) - 1 + MOD) % MOD;
    }
}