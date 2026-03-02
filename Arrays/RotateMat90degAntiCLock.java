// Rotate Mat 90deg AntiCLock

class Solution {
    public void rotateMatrix(int[][] mat) {
        // code here
        int n = mat.length;
        for (int i=0; i<n; i++) {
            for (int j=i; j<n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
        
        for (int col=0; col<n; col++) {
            int top = 0, bottom = n-1;
            while (top < bottom) {
                int temp = mat[top][col];
                mat[top][col] = mat[bottom][col];
                mat[bottom][col] = temp;
                top++;
                bottom--;
            }
        }
    }
}