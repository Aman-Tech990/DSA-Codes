class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> zeroOps = new HashMap<>();
        int[] oneOp = new int[k+2];
        int ans = Integer.MAX_VALUE, pairs = n/2;

        // Computing diff and storing in map, also computing for zero ops diff
        for (int i=0; i<pairs; i++) {
            int a = nums[i];
            int b = nums[n-i-1];

            int minVal = Math.min(a,b);
            int maxVal = Math.max(a,b);

            int currDiff = Math.abs(a-b);
            int maxDiff = Math.max(k - minVal, maxVal - 0);

            zeroOps.put(currDiff, zeroOps.getOrDefault(currDiff, 0) + 1);

            oneOp[0]++;
            oneOp[maxDiff + 1]--;
        }

        // Computing for 1 ops using DAT (Difference Array Technique)
        for (int diff = 1; diff <= k; diff++) {
            oneOp[diff] += oneOp[diff - 1];
        }

        // Computing for final result
        for (int diff=0; diff<=k; diff++) {
            int zero = zeroOps.getOrDefault(diff, 0);
            int actualOneOps = oneOp[diff] - zero;
            int twoOps = pairs - actualOneOps - zero;

            ans = Math.min(ans, actualOneOps + (twoOps * 2));
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}