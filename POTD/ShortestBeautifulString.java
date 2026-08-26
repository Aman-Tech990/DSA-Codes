class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int l = 0, r = 0, n = s.length(), count = 0;
        StringBuilder res = new StringBuilder();

        while (r < n) {
            if (s.charAt(r) == '1') {
                count++;
            }

            while (count == k) {
                String curr = s.substring(l, r+1);
                if (res.length() == 0 || curr.length() < res.length() || (curr.length() == res.length() && curr.compareTo(res.toString()) < 0)) {
                    res = new StringBuilder(curr);
                } 

                if (s.charAt(l) == '1') {
                    count--;
                }
                l++;
            }

            r++;
        }

        return res.toString();
    }
}