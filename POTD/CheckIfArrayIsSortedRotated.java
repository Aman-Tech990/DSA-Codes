class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        boolean breakPoint = false;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                if (breakPoint) {
                    return false;
                }
                breakPoint = true;
            }
        }

        if (breakPoint && nums[n - 1] > nums[0]) {
            return false;
        }

        return true;
    }
}