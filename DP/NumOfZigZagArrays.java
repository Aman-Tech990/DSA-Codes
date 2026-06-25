class Solution {

    private final int MOD = 1_000_000_007;
    private int N;
    private int M;
    private long[][][] t;

    private long solve(int i, int prevVal, int increasing) {
        if (i == N) {
            return 1;
        }

        if (t[i][prevVal][increasing] != -1) {
            return t[i][prevVal][increasing];
        }

        long ans = 0L;

        if (increasing == 1) {
            for (int nextVal=prevVal+1; nextVal<=M; nextVal++) {
                ans = (ans + solve(i+1, nextVal, 0)) % MOD;
            }
        } else {
            for (int nextVal=1; nextVal<prevVal; nextVal++) {
                ans = (ans + solve(i+1, nextVal, 1)) % MOD;
            }
        }

        return t[i][prevVal][increasing] = ans;
    }

    public int zigZagArrays(int n, int l, int r) {
        // // Memoization --> O(N*M*M) -- TLE
        // N = n;
        // M = r-l+1;

        // dp = new long[N+1][M+1][2];
        // for (long[][] row: dp) {
        //     for (long[] subRow: row) {
        //         Arrays.fill(subRow, -1L);
        //     }
        // }

        // long result = 0L;

        // for (int i=1; i<=M; i++) {
        //     // increasing 
        //     result = (result + solve(1, i, 1)) % MOD;

        //     // decreasing
        //     result = (result + solve(1, i, 0)) % MOD;
        // }

        // return (int)result;

        N = n;
        M = r-l+1;

        t = new long[N+1][M+1][2];

        // Base Case
        for (int prevVal=1; prevVal<=M; prevVal++) {
            t[N][prevVal][0] = 1;
            t[N][prevVal][1] = 1;
        }

        // Filling up DP
        for (int i=n-1; i>=1; i--) {
            long[] prefixState0 = new long[M+1]; 
            long[] prefixState1 = new long[M+1];

            for (int j=1; j<=M; j++) {
                prefixState0[j] = (prefixState0[j-1] + t[i+1][j][0]) % MOD;  
            }
            for (int j=1; j<=M; j++) {
                prefixState1[j] = (prefixState1[j-1] + t[i+1][j][1]) % MOD;  
            }

            for (int prevVal=1; prevVal<=M; prevVal++) {
                t[i][prevVal][1] = (prefixState0[M] - prefixState0[prevVal] + MOD) % MOD;
                t[i][prevVal][0] = prefixState1[prevVal-1];
            }

        }

        long result = 0L;

        for (int startVal=1; startVal<=M; startVal++) {
            // increasing
            result = (result + t[1][startVal][1]) % MOD;
            // decreasing
            result = (result + t[1][startVal][0]) % MOD;
        }

        return (int)(result);
    }
}