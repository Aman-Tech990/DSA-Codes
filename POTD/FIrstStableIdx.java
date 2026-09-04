class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;

        int[] suff = new int[n];
        suff[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = Math.min(suff[i + 1], nums[i]);
        }

        int maxi = nums[0], smallIdx = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            maxi = Math.max(maxi, nums[i]);
            if (maxi - suff[i] <= k) {
                smallIdx = Math.min(smallIdx, i);
            }
        }

        return smallIdx == Integer.MAX_VALUE ? -1 : smallIdx;
    }
}