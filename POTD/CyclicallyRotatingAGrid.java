class Solution {
    // T.C. --> O(m * n) + O(m + n) || S.C. --> O(m + n)
    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;    
        int layers = Math.min(m, n) / 2;

        for (int layer = 0; layer < layers; layer++) {

            int top = layer;
            int bottom = m - layer - 1;
            int left = layer;
            int right = n - layer - 1;

            List<Integer> nums = new ArrayList<>();

            // Top Row (left to right)
            for (int j=left; j<=right; j++) {
                nums.add(grid[top][j]);
            }

            // Last Col (top to down) 
            for (int i=top+1; i<=bottom-1; i++) {
                nums.add(grid[i][right]);
            }

            // Last Row (right to left)
            for (int j=right; j>=left; j--) {
                nums.add(grid[bottom][j]);
            }

            // First Col (bottom to top)
            for (int i=bottom-1; i>=top+1; i--) {
                nums.add(grid[i][left]);
            }

            int size = nums.size();
            int normalizedK = k % size;
            Collections.rotate(nums, -normalizedK);

            // Reassigning back to grid after K Rotation
            int idx = 0;

            // Top Row (left to right)
            for (int j=left; j<=right; j++) {
                grid[top][j] = nums.get(idx++);
            }

            // Last Col (top to down) 
            for (int i=top+1; i<=bottom-1; i++) {
                grid[i][right] = nums.get(idx++);
            }

            // Last Row (right to left)
            for (int j=right; j>=left; j--) {
                grid[bottom][j] = nums.get(idx++);
            }

            // First Col (bottom to top)
            for (int i=bottom-1; i>=top+1; i--) {
                grid[i][left] = nums.get(idx++);
            }

        }

        return grid;
    }
}