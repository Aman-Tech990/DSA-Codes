class Solution {
    public int[] validSequence(String word1, String word2) {
        int m = word1.length(), n = word2.length();

        int[] rightMatchedLen = new int[m+1];
        int i=m-1, j=n-1;
        while (i>=0) {
            if (j >=0 && word1.charAt(i) == word2.charAt(j)) {
                j--;
            } 
            rightMatchedLen[i] = n-1-j;
            i--;
        }

        int[] seq = new int[n];
        boolean powerUsed = false;

        i=0; j=0;
        while (i<m && j<n) {
            if (word1.charAt(i) == word2.charAt(j)) {
                seq[j] = i; 
                j++;
            } else if (!powerUsed && rightMatchedLen[i+1] >= (n-j-1)) {
                seq[j] = i;
                j++;
                powerUsed = true;
            }
            i++;
        }

        return j >= n ? seq : new int[0];
    }
}