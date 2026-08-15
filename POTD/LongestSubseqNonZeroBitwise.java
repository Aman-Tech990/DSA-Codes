class Solution {
    public int longestSubsequence(int[] nums) {
        int n = nums.length, totalXor = 0;
        for (int num: nums) {
            totalXor ^= num;
        }
        if (totalXor != 0) {
            return n;
        }

        boolean allZero = true;
        for (int num: nums) {
            if (num != 0) {
                allZero = false;
            }
        }

        return allZero ? 0 : n-1;
    }
}