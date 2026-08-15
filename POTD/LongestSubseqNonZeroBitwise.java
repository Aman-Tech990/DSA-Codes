class Solution {
    public int longestSubsequence(int[] nums) {
        int n = nums.length, totalXor = 0;
        boolean allZero = true;

        for (int num: nums) {
            totalXor ^= num;
            if (num != 0) {
                allZero = false;
            }
        }

        if (allZero) {
            return 0;
        }

        return (totalXor == 0) ? n-1 : n;
    }
}