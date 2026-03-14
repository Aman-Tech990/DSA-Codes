class Solution {

    private void solve(StringBuilder curr, List<String> happy, int n) {
        if (curr.length() == n) {
            happy.add(curr.toString());
            return;
        }

        for (char ch = 'a'; ch <= 'c'; ch++) {
            if (curr.length() > 0 && curr.charAt(curr.length()-1) == ch) continue;
            solve(curr.append(ch), happy, n);
            curr.deleteCharAt(curr.length()-1);
        }
    }

    public String getHappyString(int n, int k) {
        List<String> happy = new ArrayList<>();
        solve(new StringBuilder(), happy, n);
        if (k > happy.size()) return "";
        return happy.get(k-1);
    }
}