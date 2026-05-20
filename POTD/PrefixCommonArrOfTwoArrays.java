class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        // // Brute force --> T.C. -- O[n^2] || S.C. -- O(n)
        // int n = A.length;
        // boolean[] freqA = new boolean[n+1];
        // boolean[] freqB = new boolean[n+1];
        // int[] c = new int[n];

        // for (int i=0; i<n; i++) {
        //     freqA[A[i]] = true;
        //     freqB[B[i]] = true;
        //     int count = 0;
        //     for (int j=1; j<=n; j++) {
        //         if (freqA[j] && freqB[j]) {
        //             count++;
        //         }
        //     }
        //     c[i] = count;
        // }

        // return c;

        // ++++++++++++ Optimal --> T.C. & S.C == O(n) +++++++++++++++++
        int n = A.length;
        boolean[] seen = new boolean[n+1];
        int[] c = new int[n];
        int common = 0;

        for (int i=0; i<n; i++) {

            if (!seen[A[i]]) {
                seen[A[i]] = true;
            } else {
                common++;
            }

            if (!seen[B[i]]) {
                seen[B[i]] = true;
            } else {
                common++;
            }

            c[i] = common;
        }

        return c;
    }
}