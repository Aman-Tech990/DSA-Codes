class Solution {
    int m;
    int n;

    private boolean isPossible(int k, int[][] pref) {
        int minRow = Integer.MAX_VALUE, maxRow = Integer.MIN_VALUE;
        int minCol = Integer.MAX_VALUE, maxCol = Integer.MIN_VALUE;

        for (int i=0; i+k<=m; i++) {
            for (int j=0; j+k<=n; j++) {
                int sum = pref[i+k][j+k]
                        - pref[i][j+k]
                        - pref[i+k][j]
                        + pref[i][j];

                if (sum != k*k) {
                    continue;
                }

                minRow = Math.min(minRow, i);
                maxRow = Math.max(maxRow, i);

                minCol = Math.min(minCol, j);
                maxCol = Math.max(maxCol, j);
            }
        }

        if (maxRow == Integer.MIN_VALUE) {
            return false;
        }

        if (maxRow-minRow >= k || maxCol-minCol >= k) {
            return true;
        }

        return false;
    }

    public int maxArea(int[][] mat) {
        m = mat.length;
        n = mat[0].length;
        
        int[][] pref = new int[m+1][n+1];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                pref[i+1][j+1] = mat[i][j] 
                            + pref[i][j+1]
                            + pref[i+1][j]
                            - pref[i][j];
            }
        }

        int low = 1, high = Math.min(m,n), ans = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isPossible(mid, pref)) {
                ans = mid;
                low = mid+1;
            } else {
                high = mid-1;
            }
        }

        return (ans * ans);
    }
}