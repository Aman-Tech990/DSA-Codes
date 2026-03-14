class Solution {

    // O(n * 2^n-1) TC & SC
    // private void solve(StringBuilder curr, List<String> happy, int n) {
    //     if (curr.length() == n) {
    //         happy.add(curr.toString());
    //         return;
    //     }

    //     for (char ch = 'a'; ch <= 'c'; ch++) {
    //         if (curr.length() > 0 && curr.charAt(curr.length()-1) == ch) continue;
    //         solve(curr.append(ch), happy, n);
    //         curr.deleteCharAt(curr.length()-1);
    //     }
    // }

    // public String getHappyString(int n, int k) {
    //     List<String> happy = new ArrayList<>();
    //     solve(new StringBuilder(), happy, n);
    //     if (k > happy.size()) return "";
    //     return happy.get(k-1);
    // }

    //  O(n * 2^n-1) TC & O(n) S.C. Appraoch
    private void solve(StringBuilder curr, int[] count, int n, int k, StringBuilder result) {
        if (curr.length() == n) {
            count[0]++;
            if (count[0] == k) {
                result.append(curr);
            }
            return;
        }

        for (char ch = 'a'; ch <= 'c'; ch++) {
            if (curr.length() > 0 && curr.charAt(curr.length()-1) == ch) continue;
            curr.append(ch);
            solve(curr, count, n, k, result);
            curr.deleteCharAt(curr.length()-1);
            if (result.length() > 0) return;
        }
    }

    public String getHappyString(int n, int k) {
        StringBuilder result = new StringBuilder();
        int[] count = new int[1];
        solve(new StringBuilder(), count, n, k, result);
        if (k > result.length()) return "";
        return result.toString();
    }
}