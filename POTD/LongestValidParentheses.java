class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int left = 0, right = 0, maxLen = 0;

        // pehle left se right
        for (int i=0; i<n; i++) { 
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            
            if (left == right) {
                maxLen = Math.max(maxLen, left * 2);
            } else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        left = 0;
        right = 0;
        // fir right se left
        for (int i=n-1; i>=0; i--) { 
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            
            if (left == right) {
                maxLen = Math.max(maxLen, left * 2);
            } else if (left > right) {
                left = 0;
                right = 0;
            }
        }

        return maxLen;
    }
}