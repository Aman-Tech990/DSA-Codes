class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        boolean[] vowel = new boolean[26];
        vowel['a' - 'a'] = true; 
        vowel['e' - 'a'] = true; 
        vowel['i' - 'a'] = true; 
        vowel['o' - 'a'] = true; 
        vowel['u' - 'a'] = true; 

        int left = 0, right = 0, vowelCnt = 0, maxVowel = 0;
        while (right < n) {
            if (vowel[s.charAt(right) - 'a']) {
                vowelCnt++;
            }

            if (left < n && right - left + 1 > k) {
                if (vowel[s.charAt(left) - 'a']) {
                    vowelCnt--;
                }
                left++;
            }

            maxVowel = Math.max(maxVowel, vowelCnt);
            right++;
        }
        return maxVowel;
    }
}