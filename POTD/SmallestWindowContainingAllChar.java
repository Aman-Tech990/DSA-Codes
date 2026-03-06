class Solution {
    public static String minWindow(String s, String p) {
        // code here
        int l = 0, r = 0, minLength = Integer.MAX_VALUE, count = 0;
        int n = s.length(), m = p.length(), sIdx = -1;
        int[] hash = new int[256];

        for (int i = 0; i < m; i++) {
            hash[p.charAt(i)]++;
        }

        while (r < n) {
            if (hash[s.charAt(r)] > 0) {
                count++;
            }

            hash[s.charAt(r)]--;

            while (count == m) {
                if ((r - l + 1) < minLength) {
                    minLength = r - l + 1;
                    sIdx = l;
                }

                hash[s.charAt(l)]++;
                if (hash[s.charAt(l)] > 0) {
                    count--;
                }
                l++;
            }
            r++;
        }
        return sIdx == -1 ? "" : s.substring(sIdx, sIdx + minLength);
    }
}