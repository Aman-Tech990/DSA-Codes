class Solution {
    // // Memoization --> T.C. :- O(n * n) || S.C. :- O(n) + O(n)
    // private int getMax(int idx, int[] arr, int n, int k, int[] dp) {

    //     if (idx == n) return 0;

    //     if (dp[idx] != -1) return dp[idx];

    //     int maxAns = Integer.MIN_VALUE, maxi = Integer.MIN_VALUE;
    //     int len = 0;
    //     for (int j = idx; j < Math.min(n, idx + k); j++) {
    //         len++;
    //         maxi = Math.max(maxi, arr[j]);
    //         int sum = (len * maxi) + getMax(j+1, arr, n, k, dp);
    //         maxAns = Math.max(maxAns, sum);
    //     }

    //     return dp[idx] = maxAns;
    // }

    public int maxSumAfterPartitioning(int[] arr, int k) {
    // Tabulation --> T.C. :- O(n * n) || S.C. :- O(n) 
        int n = arr.length;
        int[] dp = new int[n+1];

        for (int i=n-1; i>=0; i--) {

            int maxAns = Integer.MIN_VALUE, maxi = Integer.MIN_VALUE;
            int len = 0;
            for (int j=i; j<Math.min(n, i+k); j++) {
                len++;
                maxi = Math.max(maxi, arr[j]);
                int sum = (len * maxi) + dp[j+1];
                maxAns = Math.max(maxAns, sum);
            }

            dp[i] = maxAns;
        }
        return dp[0];
    }
}