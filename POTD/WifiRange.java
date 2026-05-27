class Solution {
    public boolean wifiRange(String s, int x) {
        int n = s.length();
        
        int i = 0;
        while (i < n) {
            
            boolean found = false;
            
            for (int j=Math.max(0, i-x); j<=Math.min(i+x, n-1); j++) {
                if (s.charAt(j) == '1') {
                    i = j+x+1;
                    found = true;
                    break;
                }
            }
            
            if (!found) return false;
        }
        
        return true;
    }
}