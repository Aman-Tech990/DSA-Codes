class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        boolean breakPoint = false;

        for (int i = 0; i < n; i++) {
            if (nums[i] > nums[(i + 1) % n]) {
                if (breakPoint) {
                    return false;
                }
                breakPoint = true;
            }
        }

        return true;
    }
}