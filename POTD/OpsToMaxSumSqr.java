class Solution {

    private final int MOD = 1_000_000_007;

    public int maxSum(List<Integer> nums, int k) {
        int n = nums.size();
        int[] count = new int[32];

        for (int num: nums) {
            for (int b=0; b<32; b++) {
                if ((num & (1 << b)) != 0) {
                    count[b]++;
                }
            }
        }

        long res = 0L;
        while (k-- > 0) {
            long curr = 0L;
            for (int b=0; b<32; b++) {
                if (count[b] > 0) {
                    count[b]--;
                    curr |= (1 << b);
                }
            }

            res = (res + (curr * curr)) % MOD;
        }

        return (int)(res);
    }
}