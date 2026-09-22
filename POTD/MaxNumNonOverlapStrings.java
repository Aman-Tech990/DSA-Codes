class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        int n = s.length();

        boolean[] isValid = new boolean[26];
        int[] start = new int[26];
        int[] end = new int[26];
        Arrays.fill(start, -1);
        Arrays.fill(end, -1);

        for (int i=0; i<n; i++) {
            int c = s.charAt(i) - 'a';

            if (start[c] == -1) {
                start[c] = i;
            }

            end[c] = i;
        }

        for (int c=0; c<26; c++) {
            if (start[c] == -1) continue;

            isValid[c] = true;
            for (int i=start[c]; i<=end[c]; i++) {
                if (start[s.charAt(i) - 'a'] < start[c]) {
                    isValid[c] = false;
                    break;
                }

                end[c] = Math.max(end[c], end[s.charAt(i) - 'a']);
            }
        }

        List<String> res = new ArrayList<>();
        int lastTakenString = Integer.MAX_VALUE;
        for (int i=n-1; i>=0; i--) {
            
            int c = s.charAt(i) - 'a';
            if (!isValid[c]) continue;

            if (i == start[c] && end[c] < lastTakenString) {
                res.add(s.substring(start[c], end[c] + 1));
                lastTakenString = i;
            }
        }

        return res;
    }
}