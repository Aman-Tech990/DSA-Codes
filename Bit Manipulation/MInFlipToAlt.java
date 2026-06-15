class Solution {
    public int minFlips(String s) {
        int n = s.length();
        int startsWithZero = 0;
        int startsWithOne = 0;
        
        for (int i=0; i<n; i++) {
            char expected0 = ((i & 1) == 0) ? '0' : '1';
            char expected1 = ((i & 1) == 0) ? '1' : '0';
            
            if (s.charAt(i) != expected0) {
                startsWithZero++;
            }
            
            if (s.charAt(i) != expected1) {
                startsWithOne++;
            }
        }
        
        return Math.min(startsWithZero, startsWithOne);
    
    }
}