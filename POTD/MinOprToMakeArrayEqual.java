class Solution {
    public int minMoves(int[] nums) {
        int n = nums.length;

        int sum = 0, mini = Integer.MAX_VALUE;
        for (int i=0; i<n; i++) {
            sum += nums[i];
            mini = Math.min(mini, nums[i]);
        }

        return sum - (n * mini);
        // for (int i=0; i<n; i++) {
        //     opr += (nums[i] - mini);
        // }
        // return opr;
    }
}