class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        
        char[] half = new char[n/2];
        for (int i=0; i<n/2; i++) {
            half[i] = s.charAt(i);
        }  
        Arrays.sort(half);

        String firstHalf = new String(half);
        String secondHalf = new StringBuilder(firstHalf).reverse().toString();

        if ((n & 1) == 1) {
            return firstHalf + s.charAt(n/2) + secondHalf;
        } else {
            return firstHalf + secondHalf;
        }
    }
}