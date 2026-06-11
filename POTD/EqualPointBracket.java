class Solution {
    public int findIndex(String s) {
        int n = s.length();
        
        int[] suffix = new int[n+1];
        suffix[n-1] = s.charAt(n-1) == ')' ? 1 : 0;
        
        for (int i=n-2; i>=0; i--) {
            int val = s.charAt(i) == ')' ? 1 : 0;
            suffix[i] =  val + suffix[i+1];
        }
        
        int prefix = 0;
        for (int i=0; i<=n; i++) {
            if (prefix == suffix[i]) {
                return i;
            }
            
            if (i < n && s.charAt(i) == '(') {
                prefix++;
            }
        }
        
        return -1;
    }
}