class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long[] squares = new long[n];

        for (int i=0; i<n; i++) {
            squares[i] = (1L * nums[i] * nums[i]);
        }

        Arrays.sort(squares);

        long res = 0L;
        for (int i=0; i<n; i++) {
            if (i < n/2) {
                res -= squares[i];
            } else {
                res += squares[i];
            }
        }

        return res;
    }
}