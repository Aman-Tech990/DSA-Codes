class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int n = s.length();
        int left = 0, maxLength = -1, distinct = 0;

        int[] freq = new int[26];

        for (int right = 0; right < n; right++) {

            char ch = s.charAt(right);

            if (freq[ch - 'a'] == 0) {
                distinct++;
            }

            freq[ch - 'a']++;

            while (distinct > k) {

                char leftChar = s.charAt(left);

                freq[leftChar - 'a']--;

                if (freq[leftChar - 'a'] == 0) {
                    distinct--;
                }

                left++;
            }

            if (distinct == k) {
                maxLength = Math.max(maxLength, right - left + 1);
            }

        }

        return maxLength;

    }
}