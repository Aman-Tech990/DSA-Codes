class Solution {

    private static int getLCS(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m+1];
        
        for (int i=1; i<=n; i++) {
            int[] curr = new int[m+1];
            for (int j=1; j<=m; j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    curr[j] = 1 + prev[j-1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j-1]);
                }
            }
            prev = curr;
        }
        
        return prev[m];
        
    }
    
    public static int longestPalinSubseq(String s1) {
        String s2 = new StringBuilder(s1).reverse().toString();
        return getLCS(s1, s2);
    }
    
    static int countMin(String str) {
        // T.C. --> O(n*m) + O(n) S.C. --> O(m)
        int n = str.length();
        return (n - longestPalinSubseq(str));
    }
}