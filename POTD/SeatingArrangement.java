class Solution {
    public boolean canSeatAllPeople(int k, int[] seats) {
        int n = seats.length;
        
        if (k > n) {
            return false;
        }
        
        for (int i=0; i<n; i++) {
            
            if (seats[i] == 0) {
                
                boolean left = (i == 0 || seats[i-1] == 0);
                
                boolean right = (i == n-1 || seats[i+1] == 0);
                
                if (left && right) {
                    seats[i] = 1;
                    k--;
                }
                
                if (k == 0) {
                    return true;
                }
            }
        }
        
        return k == 0;
    }
}