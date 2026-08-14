class Solution {
    public int maximumLengthSubstring(String s) {
        int n = s.length();

        int[] freq = new int[26];
        int l = 0, r = 0, maxLen = Integer.MIN_VALUE;

        while (r < n) {
            char ch = s.charAt(r);
            freq[ch - 'a']++;

            while (freq[ch - 'a'] > 2) {
                freq[s.charAt(l) - 'a']--;
                l++;
            }

            maxLen = Math.max(maxLen, r-l+1);
            r++;
        }

        return maxLen;
    }
}