class Solution {
    public long maxTotalValue(int[] nums, int k) {
        int n = nums.length;

        int maxi = Integer.MIN_VALUE, mini = Integer.MAX_VALUE;
        for (int el: nums) {
            maxi = Math.max(maxi, el);
            mini = Math.min(mini, el);
        }

        if (maxi == Integer.MIN_VALUE || mini == Integer.MAX_VALUE) {
            return 0;
        }

        long val = maxi - mini;
        return (long)k * val;
    }
}