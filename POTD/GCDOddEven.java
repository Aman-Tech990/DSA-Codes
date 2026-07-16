class Solution {

    private int getGCD(int a, int b) {
        if (b == 0) {
            return a;
        }
        return getGCD(b, a % b);
    }

    public int gcdOfOddEvenSums(int n) {
        int oddSum = 0, evenSum = 0;
        
        int val = 1, count = 1;
        while (count <= n) {
            oddSum += val;
            val += 2;
            count++;
        }

        val = 2; 
        count = 1;
        
        while (count <= n) {
            evenSum += val;
            val += 2;
            count++;
        }

        return getGCD(oddSum, evenSum);
    }
}