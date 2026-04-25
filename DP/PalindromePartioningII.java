class Solution {

    // private boolean isPalindrome(int i, int j, String s) {

    //     while (i < j) {
    //         if (s.charAt(i) != s.charAt(j)) {
    //             return false;
    //         }
    //         i++;
    //         j--;
    //     }

    //     return true;
    // }

    private int getMin(int i, int n, String s, boolean[][] isPal, int[] dp) {
        
        if (i == n) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int mini = Integer.MAX_VALUE;
        for (int j=i; j<n; j++) {
            if (isPal[i][j]) {
                int cost = 1 + getMin(j+1, n, s, isPal, dp);
                mini = Math.min(mini, cost);
            }
        }

        return dp[i] = mini;
    }
    
    public int minCut(String s) {
        int n = s.length();

        boolean[][] isPal = new boolean[n][n];

        for (int i=0; i<n; i++) {
            isPal[i][i] = true;
        }

        for (int L=2; L<=n; L++) {
            for (int i=0; i+L-1<n; i++) {
                int j = i+L-1;
                if (s.charAt(i) == s.charAt(j)) {
                    if (L == 2) {
                        isPal[i][j] = true;
                    } else {
                        isPal[i][j] = isPal[i+1][j-1];
                    }
                }
            }
        }

        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        
        return getMin(0, n, s, isPal, dp) - 1;
    }
}

