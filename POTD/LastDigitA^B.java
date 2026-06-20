class Solution {
    
    public int getLastDigit(String a, String b) {
        
        if (b.equals("0")) {
            return 1;
        }
        
        int len = b.length();
        int start = (len == 1) ? 0 : len - 2;
        int base = a.charAt(a.length() - 1) - '0';
        
        int expo = 0;
        for (int i=start; i<len; i++) {
            expo = (expo * 10) + ((b.charAt(i) - '0') % 4);
        }
        
        if (expo == 0) {
            expo = 4;
        } 
        
        int res = 1;
        for (int i=0; i<expo; i++) {
            res = (res * base) % 10;
        }
        
        return res;
    }
};