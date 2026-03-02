class Solution {

    private void swap(int[] endZeroes, int row1, int row2) {
        int temp = endZeroes[row1];
        endZeroes[row1] = endZeroes[row2];
        endZeroes[row2] = temp;
    } 

    public int minSwaps(int[][] grid) {
        int n = grid.length;
        int[] endZeroes = new int[n];

        for (int i=0; i<n; i++) {
            int j = n-1, count = 0;
            while (j >= 0 && grid[i][j] == 0) {
                count++;
                j--;
            }
            endZeroes[i] = count;
        }

        int steps = 0;

        for (int i=0; i<n; i++) {
            int need = n - i -1;
            int j = i;
            
            while (j < n && endZeroes[j] < need) {
                j++;
            }

            if (j == n) {
                return -1;
            }

            steps += (j-i);
            
            while (j > i) {
                swap(endZeroes, j, j-1);
                j--;
            }
        }
        return steps;
    }
}