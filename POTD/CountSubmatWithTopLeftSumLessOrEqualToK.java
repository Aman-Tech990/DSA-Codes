class Solution {
    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length, count = 0; 
        int[][] mat = new int[m][n];

        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                int up = (i > 0) ? grid[i-1][j] : 0;
                int left = (j > 0) ? grid[i][j-1] : 0;
                int diag = (i > 0 && j > 0) ? grid[i-1][j-1] : 0;
                mat[i][j] = grid[i][j] + up + left - diag;

                if (mat[i][j] <= k) count++;
                if (mat[i][j] > k) break;
            }
        }
        return count;
    }
}