public class CountCommaOne {
    
}


class Solution {
    public int countCommas(int n) {
        // O(N) Appraoch
        // if (n < 1000) {
        //     return 0;
        // }
        
        // int count = 0;
        // for (int i=1000; i<=n; i++) {
        //     count++;
        // }
        // return count;

        // O(1) Approach
        // return n < 1000 ? 0 : (n-1000) + 1;
        return Math.max(n-999, 0);
    }
}