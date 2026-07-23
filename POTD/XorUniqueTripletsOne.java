class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        long ans = 1L;
        while (ans <= n) {
            ans *= 2;
        }

        return (int)ans;
    }
}