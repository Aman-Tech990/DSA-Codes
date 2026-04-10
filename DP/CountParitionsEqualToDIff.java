class Solution {
    
    private int MOD = 1_000_000_007;
    
    private int totalWays(int[] arr, int target) {
        int n = arr.length;
        int[] prev = new int[target+1];
        
        if (arr[0] == 0) {
            prev[0] = 2;
        } else {
            prev[0] = 1;
        }
        
        if (arr[0] != 0 && arr[0] <= target) prev[arr[0]] = 1;
        
        for (int i=1; i<n; i++) {
            int[] curr = new int[target+1];
            for (int t=0; t<=target; t++) {
                int notTake = prev[t];
                int take = 0;
                if (arr[i] <= t) take = prev[t-arr[i]];
                curr[t] = (take + notTake) % MOD;
            }
            prev = curr;
        }
        return prev[target];
    }
    
    public int countPartitions(int[] arr, int diff) {
        int n = arr.length;
        int totalSum = 0;
        for (int num: arr) {
            totalSum += num;
        }
        
        if ((totalSum - diff) < 0 || (totalSum - diff) % 2 != 0) {
            return 0;
        }
        
        return totalWays(arr, (totalSum - diff) / 2);
        
    }
}
