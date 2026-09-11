class Solution {

    private int n;
    private int ans = 0;

    private void solve(int i, int[] digits, boolean[] used) {
        if (i == 3) {
            ans++;
            return;
        }

        boolean[] seen = new boolean[10];

        for (int j=0; j<n; j++) {

            if (used[j]) {
                continue;
            }

            if (seen[digits[j]]) {
                continue;
            }

            if (i == 0 && digits[j] == 0) {
                continue;
            }

            if (i == 2 && (digits[j] & 1) != 0) {
                continue;
            }

            seen[digits[j]] = true;
            used[j] = true;
            solve(i+1, digits, used);
            used[j] = false;
        }
    }

    public int totalNumbers(int[] digits) {
        n = digits.length;
        solve(0, digits, new boolean[n]);
        return ans;
    }
}