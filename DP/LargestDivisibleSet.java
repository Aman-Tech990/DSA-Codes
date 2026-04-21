class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];
        int[] hash = new int[n+1];
        
        Arrays.fill(dp, 1);
        Arrays.sort(nums);

        int maxi = 1, lastIdx = 0;
        
        for (int i=0; i<n; i++) {
            hash[i] = i;
            for (int prevIdx = 0; prevIdx < i; prevIdx++) {
                if (nums[i] % nums[prevIdx] == 0 && 1 + dp[prevIdx] > dp[i]) {
                    dp[i] = 1 + dp[prevIdx];
                    hash[i] = prevIdx;
                }
            }
            if (dp[i] > maxi) {
                maxi = dp[i];
                lastIdx = i;
            } 
        }

        List<Integer> res = new ArrayList<>();
        
        while (true) {
            res.add(nums[lastIdx]);
            if (hash[lastIdx] == lastIdx) break;
            lastIdx = hash[lastIdx];
        }

        Collections.reverse(res);
        return res;

    }
}