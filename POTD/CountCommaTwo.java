class Solution {
    public long countCommas(long n) {
        if (n < 1000) {
            return 0;
        }

        long result = 0;
        long start = 1000;

        while (start <= n) {
            result += (n - start + 1);
            start *= 1000; 
        }   

        return result;
    }
}