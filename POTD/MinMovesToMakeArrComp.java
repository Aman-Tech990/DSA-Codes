class Solution {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] diff = new int[2 * limit + 2];
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - i - 1];

            int minVal = Math.min(a, b);
            int maxVal = Math.max(a, b);

            // For moves : 2
            diff[2] += 2;
            diff[2 * limit + 1] -= 2;

            int first = (minVal + 1);
            int second = (maxVal + limit);

            // For moves : 1
            diff[first] += (-1);
            diff[second + 1] -= (-1);

            // For moves : 2
            int sum = a + b;
            diff[sum] += (-1);
            diff[sum + 1] -= (-1);
        }

        // Final answer computation
        for (int sum = 2; sum <= 2 * limit; sum++) {
            diff[sum] += diff[sum - 1];
            ans = Math.min(ans, diff[sum]);
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}