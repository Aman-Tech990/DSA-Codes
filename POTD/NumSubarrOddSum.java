class Solution {
    public int numOfSubarrays(int[] arr) {
        int n = arr.length;
        int MOD = (int)(1e9+7);

        int res = 0, sum = 0, even = 1, odd = 0;
        for (int i=0; i<n; i++) {
            sum += arr[i];

            if ((sum & 1) == 0) {
                res = (res + odd) % MOD;
                even++;
            } else {
                res = (res + even) % MOD;
                odd++;
            }
        }

        return res;
    }
}