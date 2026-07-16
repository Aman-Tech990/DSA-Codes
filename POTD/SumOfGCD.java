class Solution {

    private long getGCD(long a, long b) {
        if (b == 0) {
            return a;
        }
        return getGCD(b, a % b);
    }

    public long gcdSum(int[] nums) {
        int n = nums.length;

        long[] mx = new long[n];
        mx[0] = nums[0];
        for (int i=1; i<n; i++) {
            mx[i] = Math.max(mx[i-1], nums[i]);
        }        

        long[] prefixGCD = new long[n];
        for (int i=0; i<n; i++) {
            prefixGCD[i] = getGCD(nums[i], mx[i]);
        }

        Arrays.sort(prefixGCD);
        long sum = 0L;

        int low = 0, high = n-1;
        while (low < high) {
            long p1 = prefixGCD[low++];
            long p2 = prefixGCD[high--];
            long gcd = getGCD(p1, p2);
            sum += gcd;
        }

        return sum;
    }
}