class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length, ans = 0;

        for (int i = 0; i < n; i++) {
            int majElmCount = 0;
            for (int j = i; j < n; j++) {
                if (nums[j] == target) {
                    majElmCount++;
                }

                if (majElmCount > (j - i + 1) / 2) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
