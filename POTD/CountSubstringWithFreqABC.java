class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] freq = new int[26];

        int l = 0, r = 0, count = 0;

        while (r < n) {
            freq[s.charAt(r) - 'a']++;

            while (freq[0] >= 1 && freq[1] >= 1 && freq[2] >= 1) {
                count += (n-r);
                freq[s.charAt(l) - 'a']--;
                l++;
            }

            r++;
        }

        return count;
    }
}