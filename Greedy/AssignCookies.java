class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int count = 0;

        Arrays.sort(g);
        Arrays.sort(s);

        int n = g.length, m = s.length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (s[i] >= g[j] && g[j] != -1) {
                    g[j] = -1;
                    count++;
                    break;
                }
            }
        }

        return count;
    }
}