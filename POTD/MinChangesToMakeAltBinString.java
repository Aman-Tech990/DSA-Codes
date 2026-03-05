class Solution {
    public int minOperations(String s) {
        int n = s.length(), count = 0;

        for (int i=0; i<n; i++) {
            if (i % 2 == 0) {
                count += (s.charAt(i) == '0') ? 1 : 0;
            } else {
                count += (s.charAt(i) == '1') ? 1 : 0;
            }
        }

        return Math.min(count, n - count);
    }
}