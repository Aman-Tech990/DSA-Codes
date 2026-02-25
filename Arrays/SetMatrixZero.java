class Solution {
    public void setMatrixZeroes(int[][] mat) {
        // code here
        // int n = mat.length, m = mat[0].length;
        // Brute-Better Appraoch 
        // boolean[] row = new boolean[n];
        // boolean[] col = new boolean[m];
        
        // for (int i=0; i<n; i++) {
        //     for (int j=0; j<m; j++) {
        //         if (mat[i][j] == 0) {
        //             row[i] = true;
        //             col[j] = true;
        //         }
        //     }
        // }
        
        // for (int i=0; i<n; i++) {
        //     for (int j=0; j<m; j++) {
        //         if (row[i] || col[j]) {
        //             mat[i][j] = 0;
        //         }
        //     }
        // }
        
        // Optimal-Inplace Appraoch
        int n = mat.length, m = mat[0].length;
        int col0 = 1;
        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                if (mat[i][j] == 0) {
                    mat[i][0] = 0;
                    if (j != 0) {
                        mat[0][j] = 0;
                    } else {
                        col0 = 0;
                    }
                }
            }
        }
        
        for (int i=1; i<n; i++) {
            for(int j=1; j<m; j++) {
                if (mat[i][0] == 0 || mat[0][j] == 0) {
                    mat[i][j] = 0;
                }
            }
        }
        
        if (mat[0][0] == 0) {
            for (int j=0; j<m; j++) {
                mat[0][j] = 0;
            }
        }
        
        if (col0 == 0) {
            for (int i=0; i<n; i++) {
                mat[i][0] = 0;
            }
        }
    }
}