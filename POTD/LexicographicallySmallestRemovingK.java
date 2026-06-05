class Solution {

    public String lexicographicallySmallest(String s, int k) {
        int n = s.length();

        if ((n & (n - 1)) == 0) {
            k /= 2;
        } else {
            k *= 2;
        }

        if (k >= n) {
            return "-1";
        }

        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {

            while (!sb.isEmpty() && k > 0 && sb.charAt(sb.length() - 1) > ch) {
                sb.deleteCharAt(sb.length() - 1);
                k--;
            }

            sb.append(ch);
        }

        while (k > 0) {
            sb.deleteCharAt(sb.length() - 1);
            k--;
        }

        if (sb.length() == 0) {
            return "-1";
        }

        return sb.toString();
    }
}