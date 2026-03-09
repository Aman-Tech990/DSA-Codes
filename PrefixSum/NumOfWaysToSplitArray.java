class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length, split = 0;
        long totalSum = 0;
        for (int num: nums) {
            totalSum += num;
        }

        long leftSum = 0;
        for (int i=0; i<n-1; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            if (leftSum >= rightSum) {
                split++;
            }
        }

        return split;

    }
}