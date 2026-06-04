class Solution {
    public int totalWaviness(int num1, int num2) {
        int waviness = 0;
        
        for (int i=num1; i<=num2; i++) {
            String s = String.valueOf(i);
            
            for (int j=1; j<=s.length()-2; j++) {
                int prev = s.charAt(j-1) - '0';
                int curr = s.charAt(j) - '0';  
                int next = s.charAt(j+1) - '0';
                
                if (curr > prev && curr > next) {
                    // peak cond
                    waviness++;
                } else if (curr < prev && curr < next) {
                    // valley cond
                    waviness++;
                }
            
            }
        }

        return waviness;
    }
}