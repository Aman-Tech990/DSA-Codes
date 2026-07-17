class Solution {
    public int calculate(String s) {
        int number = 0;
        int result = 0;
        int sign = 1;

        Deque<Integer> stk = new ArrayDeque<>();

        for (char ch: s.toCharArray()) {
            if (Character.isDigit(ch)) {
                number = (number * 10) + (ch - '0');
            } else if (ch == '+') {
                result += (sign * number);
                number = 0;
                sign = 1;
            } else if (ch == '-') {
                result += (sign * number);
                number = 0;
                sign = -1;  
            } else if (ch == '(') {
                stk.push(result);
                stk.push(sign);

                number = 0;
                result = 0;
                sign = 1;
            } else if (ch == ')') {
                result += (number * sign);
                number = 0;

                int stackSign = stk.poll();
                int lastRes = stk.poll();

                result *= (stackSign);
                result += lastRes;
            }
        }

        result += (sign * number);
        return result;
    }
}