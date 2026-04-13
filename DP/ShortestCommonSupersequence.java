class Main {
    
    private static void shortestCommonSupersequence(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        System.out.println("DP Table:");
        for (int[] row: dp) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println();
        
        // // Printing LCS
        // int len = dp[n][m];
        // int i = n, j = m;
        // char[] res = new char[len+1];
        // int idx = len-1;
        
        // while (i > 0 && j > 0) {
        //     if (s1.charAt(i-1) == s2.charAt(j-1)) {
        //         res[idx--] = s1.charAt(i-1);
        //         i--; j--;
        //     } else if (dp[i-1][j] > dp[i][j-1]) {
        //         i--;
        //     } else {
        //         j--;
        //     }
        // }
        // System.out.println("LCS is: " + new String(res));
        
        // Printing Shortest Common Supersequence
        int i = n, j = m;
        StringBuilder sb = new StringBuilder();
        
        while (i > 0 && j > 0) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                sb.append(s1.charAt(i-1));
                i--; j--;
            } else if (dp[i-1][j] > dp[i][j-1]) {
                sb.append(s1.charAt(i-1));
                i--;
            } else {
                sb.append(s2.charAt(j-1));
                j--;
            }
        }
        
        while (i > 0) {
            sb.append(s1.charAt(i-1));
            i--;
        } 
        while (j > 0) {
            sb.append(s2.charAt(j-1));
            j--;
        }
        
        System.out.println("Shortest Common Supersequence is: " + sb.reverse().toString());
    }
    
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        shortestCommonSupersequence(s1, s2);
    }
}