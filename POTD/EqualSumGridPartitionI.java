class Solution {
    public boolean canPartitionGrid(int[][] grid) {

        int m = grid.length, n = grid[0].length;

        long[] rowSum = new long[m];
        long[] colSum = new long[n];
        long total = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                total += grid[i][j];
                rowSum[i] += grid[i][j];
                colSum[j] += grid[i][j];
            }
        }

        if (total % 2 != 0) {
            return false;
        }

        // Checking for Horizontal Split
        long upper = 0;
        for (int i = 0; i < m; i++) {
            upper += rowSum[i];
            long lower = total - upper;
            if (upper == lower) {
                return true;
            }
        }

        // Checking for Vertical Split
        long left = 0;
        for (int j = 0; j < n; j++) {
            left += colSum[j];
            long right = total - left;
            if (left == right) {
                return true;
            }
        }

        return false;

    }
}