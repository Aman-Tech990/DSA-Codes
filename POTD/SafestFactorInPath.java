class Pair {
    int row;
    int col;

    public Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {

    int n;
    int[][] dir = { {0, -1}, {1, 0}, {0, 1}, {-1, 0}};

    private boolean check(int[][] nearDistThief, int safeFactor) {
        if (nearDistThief[0][0] < safeFactor || nearDistThief[n-1][n-1] < safeFactor) {
            return false;
        }
        
        boolean[][] visited = new boolean[n][n];
        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(0,0));
        visited[0][0] = true;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                Pair curr = q.poll();
                int row = curr.row;
                int col = curr.col;
                
                if (row == n-1 && col == n-1) {
                    return true;
                }

                for (int[] d: dir) {
                    int nrow = row + d[0];
                    int ncol = col + d[1];

                    if (nrow < 0 || nrow >= n || ncol < 0 || ncol >= n || visited[nrow][ncol] || nearDistThief[nrow][ncol] < safeFactor) {
                        continue;
                    }

                    q.offer(new Pair(nrow, ncol));
                    visited[nrow][ncol] = true;
                }
            }
        }

        return false;
    }

    public int maximumSafenessFactor(List<List<Integer>> grid) {
        n = grid.size();
        boolean[][] visited = new boolean[n][n];
        int[][] nearDistThief = new int[n][n];
        Queue<Pair> q = new ArrayDeque<>();

        // Multi-source BFS
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                if (grid.get(i).get(j) == 1) {
                    q.offer(new Pair(i, j));
                    visited[i][j] = true;
                }
            }
        }

        // Precompute Manhaaton Array
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                Pair curr = q.poll();
                int row = curr.row;
                int col = curr.col;
                nearDistThief[row][col] = level;

                for (int[] d: dir) {
                    int nrow = row + d[0];
                    int ncol = col + d[1];

                    if (nrow < 0 || nrow >= n || ncol < 0 || ncol >= n || visited[nrow][ncol]) {
                        continue;
                    }

                    q.offer(new Pair(nrow, ncol));
                    visited[nrow][ncol] = true;
                }
            }

            level++;
        }

        // Binary Search on Answer
        int low = 0;
        int high = 400;
        int result = 0;

        while (low <= high) {
            int mid = low + (high-low) / 2;
            
            if (check(nearDistThief, mid)) {
                result = mid;
                low = mid+1;
            } else {
                high = mid-1;
            }

        }

        return result;
    }
}