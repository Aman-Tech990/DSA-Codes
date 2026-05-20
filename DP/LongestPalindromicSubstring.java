class Solution {
    // Memoization --> T.C. = O(n^2) || S.C. = O(n^2) + O(n)
    int[][] dp = new int[1001][1001];
    private boolean solve(int i, int j, String s) {
        if (i >= j) {
            return true;
        }

        if (dp[i][j] != -1) {
            return dp[i][j] == 1;
        }

        if (s.charAt(i) != s.charAt(j)) {
            dp[i][j] = 0;
            return false;
        }

        boolean ans = solve(i+1, j-1, s);
        dp[i][j] = ans ? 1 : 0;

        return ans;
    }

    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        int sp = -1;

        for (int[] row: dp) {
            Arrays.fill(row, -1);
        }

        for (int i=0; i<n; i++) {
            for (int j=i; j<n; j++) {

                if (solve(i, j, s)) {
                    if ((j-i+1) > maxLen) {
                        maxLen = j-i+1;
                        sp = i;
                    }
                }
            }
        }

        return s.substring(sp, sp + maxLen);
    }
}