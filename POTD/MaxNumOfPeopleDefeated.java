class Solution {
    int maxPeopleDefeated(int p) {
        int count = 0;
        int i = 1;
        
        while (i*i <= p) {
            count++;
            p -= (i*i);
            i++;
        }
        
        return count;
    }
};