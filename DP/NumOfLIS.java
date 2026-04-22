class Solution {
    public int numberofLIS(int arr[]) {
        // Code here
        int n = arr.length;
        int[] dp = new int[n];
        int[] count = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(count, 1);
        
        for (int i=0; i<n; i++) {
            for (int j=0; j<i; j++) {
                if (arr[i] > arr[j] && 1 + dp[j] > dp[i]) {
                    dp[i] = 1 + dp[j];
                    count[i] = count[j];
                } else if (arr[i] > arr[j] && 1 + dp[j] == dp[i]) {
                    count[i] += count[j];
                }
            }
        }
        
        int maxi = 1;
        for (int i=0; i<n; i++) {
            maxi = Math.max(maxi, dp[i]);
        }
        
        int total = 0;
        for (int i=0; i<n; i++) {
            if (dp[i] == maxi) {
                total += count[i];
            }
        }
        
        return total;
    }
}