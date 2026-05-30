class Solution {
    
    private long solve(int idx, int prevSum, String s, int n, long[][] dp) {
        if (idx == n) {
            return 1;
        }
        
        if (dp[idx][prevSum] != -1) {
            return dp[idx][prevSum];
        }
        
        long count = 0;
        int currSum = 0;
        
        for (int i=idx; i<n; i++) {
            currSum += s.charAt(i) - '0';
            
            if (currSum >= prevSum) {
                count += solve(i+1, currSum, s, n, dp);
            }
        }
        
        return dp[idx][prevSum] = count;
    }
    
    public int validGroups(String s) {
        int n = s.length();
        long[][] dp = new long[n][901];
        
        for (long[] row: dp) {
            Arrays.fill(row, -1);
        }
        
        return (int)solve(0, 0, s, n, dp);
    }
}    


