class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        int left = 0, right = 0;
        long sum = 0, maxSum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        while (right < n) {
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);
            sum += nums[right];

            while (map.get(nums[right]) > 1 || (right-left+1) > k) {
                map.put(nums[left], map.get(nums[left]) - 1);
                if (map.get(nums[left]) == 0) map.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            if (right-left+1 == k) {
                maxSum = Math.max(maxSum, sum);
            }
            right++;
        }
        return maxSum;
    }
}