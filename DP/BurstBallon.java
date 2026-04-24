class Solution {
    // // Memoization --> T.C. :- O(n * n) + O(n) S.C. :- O(n * n) + O(n)
    // private int getMax(int i, int j, List<Integer> list, int[][] dp) {
        
    //     if (i > j) return 0;

    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }

    //     int maxi = Integer.MIN_VALUE;
    //     for (int idx=i; idx<=j; idx++) {
    //         int cost = (list.get(i-1) * list.get(idx) * list.get(j+1)) + getMax(i, idx-1, list, dp) + getMax(idx+1, j, list, dp);
    //         maxi = Math.max(maxi, cost);
    //     }

    //     return dp[i][j] = maxi;
    // }

    public int maxCoins(int[] nums) {
    // Tabulation --> T.C. :- O(n * n) + O(n) S.C. :- O(n * n)
        int n = nums.length;

        List<Integer> list = new ArrayList<>();
        list.add(1);
        for (int num: nums) {
            list.add(num);
        }
        list.add(1);

        int[][] dp = new int[n+2][n+2];
        for (int i=n; i>=1; i--) {
            for (int j=1; j<=n; j++) {
                
                if (i > j) continue;
                
                int maxi = Integer.MIN_VALUE;
                for (int idx=i; idx<=j; idx++) {
                    int cost = (list.get(i-1) * list.get(idx) * list.get(j+1)) + dp[i][idx-1] + dp[idx+1][j];
                    maxi = Math.max(maxi, cost);
                }
                
                dp[i][j] = maxi;
            }
        }

        return dp[1][n];

    }
}