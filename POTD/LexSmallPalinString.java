class Solution {
    char midOddChar = '$';
    int halfLen = 0;
    String res = "";

    private boolean solve(StringBuilder sb, int i, String target, int[] count, boolean greater) {
        if (sb.length() == halfLen) {
            StringBuilder candidate = new StringBuilder(sb);
            StringBuilder rightHalf = new StringBuilder(sb);
            rightHalf.reverse();

            if (midOddChar != '$') {
                candidate.append(midOddChar);
            }

            candidate.append(rightHalf);

            if (candidate.toString().compareTo(target) > 0) {
                res = candidate.toString();
                return true;
            } else {
                return false;
            }
        }


        for (int ch = 'a'; ch <= 'z'; ch++) {
            if (count[ch - 'a'] == 0) {
                continue;
            }

            if (!greater && ch < target.charAt(i)) {
                continue;
            }

            sb.append((char)ch);
            count[ch - 'a']--;

            boolean isGreater = greater || ch > target.charAt(i);

            if (solve(sb, i+1, target, count, isGreater)) {
                return true;
            }

            sb.deleteCharAt(sb.length() - 1);
            count[ch - 'a']++;
        }

        return false;
    }

    public String lexPalindromicPermutation(String s, String target) {
        midOddChar = '$';
        res = "";
        
        int n = s.length();
        halfLen = n/2;

        int[] count = new int[26];
        for (int i=0; i<n; i++) {
            char ch = s.charAt(i);
            count[ch - 'a']++;
        }

        int oddCount = 0;
        for (int i=0; i<26; i++) {
            if (count[i] % 2 != 0) {
                oddCount++;
                midOddChar = (char)('a' + i);
            }
        }

        if (oddCount > 1) {
            return "";
        }

        for (int i=0; i<26; i++) {
            count[i] /= 2;
        }

        solve(new StringBuilder(), 0, target, count, false);

        return res;
    }
}