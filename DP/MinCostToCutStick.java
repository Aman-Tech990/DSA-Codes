class Solution {
    // // Memoization --> T.C. :- O(n * n) + O(n) S.C. :- O(n * n) + O(n)
    // private int getMinCost(int i, int j, List<Integer> list, int[][] dp) {
        
    //     if (i > j) return 0;

    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }

    //     int mini = Integer.MAX_VALUE;
    //     for (int idx = i; idx <= j; idx++) {
    //         int cost = (list.get(j+1) - list.get(i-1)) + getMinCost(i, idx-1, list, dp) + getMinCost(idx+1, j, list, dp);
    //         mini = Math.min(mini, cost);
    //     }

    //     return dp[i][j] = mini;
    // }

    public int minCost(int n, int[] cuts) {
        // Tabulation --> T.C. :- O(n * n) + O(n) S.C. :- O(n * n)
        List<Integer> list = new ArrayList<>();
        
        for (int cut : cuts) {
            list.add(cut);
        }

        list.add(0);
        list.add(n);
        Collections.sort(list);

        int c = cuts.length;

        int[][] dp = new int[c + 2][c + 2];
        
        for (int i=c; i>=1; i--) {
            for (int j=1; j<=c; j++) {
                if (i > j) continue;
                int mini = Integer.MAX_VALUE;
                for (int idx = i; idx <= j; idx++) {
                    int cost = (list.get(j+1) - list.get(i-1)) + dp[i][idx-1] + dp[idx+1][j];
                    mini = Math.min(mini, cost);
                }
                dp[i][j] = mini;
            }
        }
        return dp[1][c];
    }
}