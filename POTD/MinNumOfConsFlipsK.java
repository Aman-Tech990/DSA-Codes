class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length, currentFlips = 0, totalFlips = 0;

        boolean[] flipped = new boolean[n];
        for (int i=0; i<n; i++) {
            if (i >= k && flipped[i-k]) {
                currentFlips--;
            }

            if (currentFlips % 2 == nums[i]) {

                if (i + k > n) {
                    return -1;
                }
                
                currentFlips++;
                totalFlips++;
                flipped[i] = true;
            }
        }
        return totalFlips;
    }
}