class Solution {

    private boolean freqMatch(int[] freqS1, int[] windFreq) {
        for (int i=0; i<26; i++) {
            if (freqS1[i] != windFreq[i]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        int n = s2.length(), k = s1.length();

        if (k > n) return false;

        int windowSize = s1.length();
        int[] freqS1 = new int[26];

        for (char c: s1.toCharArray()) {
            freqS1[c - 'a']++;
        }

        for (int i = 0; i < n; i++) {
           
            int[] windFreq = new int[26];
            int windIdx = 0, idx = i;

            while (windIdx < k && idx < n) {
                windFreq[s2.charAt(idx) - 'a']++;
                windIdx++; idx++;
            }

            if (freqMatch(freqS1, windFreq)) return true;
        }
        return false;
    }
}