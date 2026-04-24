class Solution {
    // Memoization --> T.C :- O(n * n * 2) + O(n) || S.C :- O(n * n * 2) + O(N)
    private static int totalWays(int i, int j, int isTrue, String s, int[][][] dp) {
        
        if (i > j) return 0;
    
        if (i == j) {
            if (isTrue == 1) {
                return s.charAt(i) == 'T' ? 1 : 0;
            } else {
                return s.charAt(i) == 'F' ? 1 : 0;
            }
        }
        
        if (dp[i][j][isTrue] != -1) {
            return dp[i][j][isTrue];
        }
        
        int ways = 0;
        for (int idx = i+1; idx <= j-1; idx += 2) {
            
            int lT = totalWays(i, idx-1, 1, s, dp);
            int lF = totalWays(i, idx-1, 0, s, dp);
            int rT = totalWays(idx+1, j, 1, s, dp);
            int rF = totalWays(idx+1, j, 0, s, dp);
            
            if (s.charAt(idx) == '&') {
                if (isTrue == 1) {
                    ways += (lT * rT);
                } else {
                    ways += (lT * rF) + (lF * rT) + (lF * rF);
                }
            } else if (s.charAt(idx) == '|') {
                if (isTrue == 1) {
                    ways += (lT * rT) + (lT * rF) + (lF * rT);
                } else {
                    ways += (lF * rF); 
                }
            } else {
                if (isTrue == 1) {
                    ways += (lT * rF) + (lF * rT);
                } else {
                    ways += (lT * rT) + (lF * rF);
                }
            }
            
        }
        
        return dp[i][j][isTrue] = ways;
        
    }    
    
    static int countWays(String s) {
        
        int n = s.length();
        int[][][] dp = new int[n][n][2];
        
        for (int[][] row: dp) {
            for (int[] subRow: row) {
                Arrays.fill(subRow, -1);
            }
        }
        
        return totalWays(0, n-1, 1, s, dp);
    }
}