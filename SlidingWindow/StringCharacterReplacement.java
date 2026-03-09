class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();

        int left = 0, right = 0;
        int maxFreq = 0, maxLen = 0;

        while (right < n) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);
            int windowSize  = right - left + 1;
 
            if (windowSize - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            windowSize = right - left + 1;  
            maxLen = Math.max(maxLen, windowSize);
            right++;
        }
        return maxLen;
    }
}