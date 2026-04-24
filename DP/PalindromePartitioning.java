class Solution {

    private void solve(int i, int n, String s, List<String> curr, List<List<String>> res, boolean[][] dp) {
        
        if (i == n) {
            res.add(new ArrayList<>(curr)); 
            return;
        }

        for (int j = i; j < n; j++) {
            if (dp[i][j]) {
                curr.add(s.substring(i, j+1));
                solve(j+1, n, s, curr, res, dp);
                curr.remove(curr.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {
        
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        List<String> curr = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int L = 2; L <= n; L++) {
            for (int i = 0; i + L - 1 < n; i++) {
                
                int j = i + L - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    if (L == 2) {
                        dp[i][j] = true;
                    } else {
                        dp[i][j] = dp[i+1][j-1];
                    }
                }
            }
        }

        solve(0, n, s, curr, res, dp);
        return res;
    }
}