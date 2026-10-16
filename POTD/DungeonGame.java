class Solution {
    
    int m;
    int n;
    int[][] dp;
    
    private int solve(int i, int j, int[][] dungeon) {
        if (i >=m || j >= n) {
            return (int)(1e9);
        }

        if (i == m-1 && j == n-1) {
            if (dungeon[i][j] > 0) {
                return 1;
            } else {
                return Math.abs(dungeon[i][j]) + 1;
            }
        }

        if (dp[i][j] != (int)(1e9)) {
            return dp[i][j];
        }

        int right = solve(i, j+1, dungeon);
        int down = solve(i+1, j, dungeon);

        int res = Math.min(right, down) - dungeon[i][j];
        
        return dp[i][j] = res > 0 ? res : 1; 
    }
    
    public int calculateMinimumHP(int[][] dungeon) {
        m = dungeon.length;
        n = dungeon[0].length;
        dp = new int[m][n];

        // ____TABU____
        for (int i=m-1; i>=0; i--) {
            for (int j=n-1; j>=0; j--) {
                
                if (i == m-1 && j == n-1) {
                    if (dungeon[i][j] > 0) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = Math.abs(dungeon[i][j]) + 1; 
                    }
                } else {
                    int down = (i+1 >= m) ? (int)(1e9) : dp[i+1][j];
                    int right = (j+1 >= n) ? (int)(1e9) : dp[i][j+1];
                    int res = Math.min(down, right) - dungeon[i][j];

                    dp[i][j] = res > 0 ? res : 1;
                }

            }
        }

        return dp[0][0];

        // // ____MEMO____
        // for (int[] row: dp) {
        //     Arrays.fill(row, (int)(1e9));
        // }
        // return solve(0, 0, dungeon);
    }
}