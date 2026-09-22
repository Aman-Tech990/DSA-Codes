class Solution {

    // private long getProd(int i, int j, int[] nums, int k) {

    //     long prod = 1L;
    //     for (int x=i; x<=j; x++) {
    //         prod = (prod * nums[x]) % k;
    //     }

    //     return prod;
    // }

    public long[] resultArray(int[] nums, int k) {
        int n = nums.length;
        long[] result = new long[k];
        long[] prevCount = new long[k];

        for (int i=0; i<n; i++) {

            long[] currCount = new long[k];
            currCount[nums[i] % k]++; // current remainder element count

            for (int oldRem = 0; oldRem < k; oldRem++) {
                long newRem = (1L * oldRem * (nums[i] % k)) % k;
                currCount[(int) newRem] += prevCount[oldRem];
            }

            prevCount = currCount;

            for (int x = 0; x < k; x++) {
                result[x] += prevCount[x];
            }
        }

        return result;

        // for (int i=0; i<n; i++) {
        //     long prod = 1L;
        //     for (int j=i; j<n; j++) {
        //         prod = (prod * nums[j]) % k;
        //         result[(int)prod]++;
        //     }
        // }

        // return result;
    }
}