class Solution {
    public int scoreOfParentheses(String s) {
        int n = s.length();
        Stack<Integer> stk = new Stack<>();

        int score = 0;
        for (int i=0; i<n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stk.push(score);
                score = 0;
            } else {
                if (s.charAt(i-1) == '(') {
                    score = stk.peek() + 1;
                } else {
                    score = stk.peek() + (2 * score);
                }
                stk.pop();
            }
        }

        return score;
    }
}