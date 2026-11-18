class Solution {
    public int minChanges(String s) {
        int n = s.length();
        int opr = 0;

        for (int i=1; i<n; i++) {
            if ((i & 1) == 1) {
                if (s.charAt(i) != s.charAt(i-1)) {
                    opr++;
                }
            }
        }

        return opr;
    }
}