class Solution {
    public int minMoves2(int[] nums) {
        int n = nums.length, moves = 0;
        Arrays.sort(nums);

        for (int i=0; i<n; i++) {
            moves += Math.abs(nums[i] - nums[i/2]);
        }

        return moves;
    }
}  