class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        // int[] pref = new int[n];
        // pref[0] = 1;
        // for (int i=1; i<n; i++) {
        //     pref[i] = pref[i-1] * nums[i-1];
        // }

        // int[] suff = new int[n];
        // suff[n-1] = 1;
        // for (int i=n-2; i>=0; i--) {
        //     suff[i] = suff[i+1] * nums[i+1];
        // } 

        // for (int i=0; i<n; i++) {
        //     res[i] = pref[i] * suff[i];
        // }

        // Space Optimized 
        res[0] = 1;
        for (int i=1; i<n; i++) {
            res[i] = res[i-1] * nums[i-1];
        }

        int suffix = 1;
        for(int i=n-2; i>=0; i--) {
            suffix *= nums[i+1];
            res[i] *= suffix;
        }

        return res;
    }
}