class Solution {
    public char processStr(String s, long k) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        long l = 0L;
        
        // Conceptually build the string
        for (int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if (ch == '*') {
                if (l > 0) {
                    l--;
                }
            } else if (ch == '#') {
                l *= 2;
            } else if (ch == '%') {
                continue;
            } else {
                l++;
            }
        }
        
        if (k >= l) {
            return '.';
        } 

        // Backtrack to find kth char 
        for (int i=n-1; i>=0; i--) {
            char ch = s.charAt(i);
            if (ch == '%') {
                k = l - k - 1;
            } else if (ch == '#') {
                l = l / 2;
                k = (k >= l) ? k - l : k; 
            } else if (ch == '*') {
                l++;
            } else {
                l--;
                if (l == k) {
                    return ch;
                }
            }
        }

        return '.'; // not found
    }
}