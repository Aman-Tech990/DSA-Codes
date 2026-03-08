class Solution {
    public int smallestBalancedIndex(int[] nums) {
        int n = nums.length;
        if (n == 1) return -1;

        long[] suffix = new long[n + 1];
        suffix[n] = 1;

        long LIMIT = 100_000_000_000000L;

        for (int i = n - 1; i >= 0; i--) {
            if (suffix[i + 1] > LIMIT / nums[i]) {
                suffix[i] = LIMIT + 1;
            } else {
                suffix[i] = suffix[i + 1] * nums[i];
            }
        }

        long prefSum = 0;

        for (int i = 0; i < n; i++) {

            long rightProd = suffix[i + 1];

            if (prefSum == rightProd) return i;

            prefSum += nums[i];

            if (prefSum > LIMIT) break;
        }

        return -1;
    }
}