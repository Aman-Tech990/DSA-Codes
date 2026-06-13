class Solution {

    private int solve(int l, int r, String s, Integer[][] dp) {
        if (l == r) {
            return 1;
        }

        if (l > r) {
            return 0;
        }

        if (dp[l][r] != null) {
            return dp[l][r];
        }

        int i=l;
        while (i <= r && s.charAt(i) == s.charAt(l)) {
            i++;
        }

        if (i == r+1) {
            return 1;
        }

        int basic = 1 + solve(i, r, s, dp); // aaaaabbbbb
        int greed = Integer.MAX_VALUE; // aba

        for (int j=i; j<=r; j++) {
            if (s.charAt(j) == s.charAt(l)) {
                int ans = solve(i, j-1, s, dp) + solve(j, r, s, dp);
                greed = Math.min(greed, ans);
            }
        }

        return dp[l][r] = Math.min(basic, greed);
    }

    public int strangePrinter(String s) {
        int n = s.length();
        Integer[][] dp = new Integer[n][n];

        return solve(0, n-1, s, dp);
    }
}