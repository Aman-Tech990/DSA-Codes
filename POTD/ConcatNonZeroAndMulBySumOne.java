class Solution {
    public long sumAndMultiply(int n) {
        String s = String.valueOf(n);
        StringBuilder sb = new StringBuilder();
        long len = s.length(), sum = 0L;

        for (int i=0; i<len; i++) {
            char ch = s.charAt(i);
            if ((ch - '0') != 0) {
                sum += (ch - '0');
                sb.append(ch);
            }
        }

        if (sb.length() == 0) {
            return 0L;
        }
        
        long nonZero = Long.parseLong(sb.toString());
        return (nonZero * sum);
    }
}
