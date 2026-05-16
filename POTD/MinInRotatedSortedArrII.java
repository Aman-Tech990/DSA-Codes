class Solution {
    public int findMin(int[] nums) {
       int n = nums.length;
        int l = 0, r = n-1, ans = Integer.MAX_VALUE;
        while (l <= r) {
            int mid = l + (r-l) / 2;
            if (nums[mid] > nums[r]) {
                l = mid+1;
            } else if (nums[mid] < nums[r]) {
                ans = Math.min(ans, nums[mid]);
                r = mid-1;
            } else {
                ans = Math.min(ans, nums[mid]);
                r--;
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}