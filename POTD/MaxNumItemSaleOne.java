class Solution {

    private int minPrice = Integer.MAX_VALUE;
    private int copies[];
    private int[][] dp;

    private int solve(int n, int[][] items, int budget) {
        if (n == 0) {
            return (budget / minPrice);
        }

        if (dp[n][budget] != -1) {
            return dp[n][budget];
        }

        int take = 0;
        int price = items[n-1][1];
        if (price <= budget) {
            take = 1 + copies[n-1] + solve(n-1, items, budget - price);
        }
        int skip = solve(n-1, items, budget);

        return dp[n][budget] = Math.max(take, skip);
    }

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        copies = new int[n];

        for (int i=0; i<n; i++) {
            minPrice = Math.min(minPrice, items[i][1]);
            int copy = 0;
            for (int j=0; j<n; j++) {
                if (i == j) continue;
                if (items[j][0] % items[i][0] == 0) {
                    copy++;
                }
            }
            copies[i] = copy;
        }

        // ____TABU____
        dp = new int[n+1][budget+1];
        for (int b=0; b<=budget; b++) {
            dp[0][b] = (b / minPrice);
        }

        for (int i=1; i<=n; i++) {
            for (int b=0; b<=budget; b++) {
                int take = 0;
                int price = items[i-1][1];
                
                if (price <= b) {
                    take = 1 + copies[i-1] + dp[i-1][b - price];
                }
                int skip = dp[i-1][b];

                dp[i][b] = Math.max(take, skip);
            }
        }

        return dp[n][budget];

        // _____MEMO____
        // for (int[] row: dp) {
        //     Arrays.fill(row, -1);
        // }

        // return solve(n, items, budget);

    }
}