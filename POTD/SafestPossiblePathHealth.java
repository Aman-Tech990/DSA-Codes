class Pair {
    int row;
    int col;
    public Pair (int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {

    int[][] dir = { {0,-1}, {1,0}, {0,1}, {-1,0}};

    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        
        Deque<Pair> dq = new ArrayDeque<>();
        int[][] res = new int[m][n];
        for (int[] row: res) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        res[0][0] = grid.get(0).get(0);
        dq.addFirst(new Pair(0, 0));

        while (!dq.isEmpty()) {
            Pair curr = dq.pollFirst();
            int row = curr.row;
            int col = curr.col;

            for (int[] d: dir) {
                int nrow = row + d[0];
                int ncol = col + d[1];

                if (nrow < 0 || nrow >= m || ncol < 0 || ncol >= n) {
                    continue;
                }

                if (res[row][col] + grid.get(nrow).get(ncol) < res[nrow][ncol]) {
                    res[nrow][ncol] = res[row][col] + grid.get(nrow).get(ncol);

                    if (grid.get(row).get(col) == 0) {
                        dq.addFirst(new Pair(nrow, ncol));
                    } else {
                        dq.addLast(new Pair(nrow, ncol));
                    }
                }
            }
        }
        
        int x = res[m-1][n-1];
        return (health - x) >= 1;
    }
}