class Solution {
    public String profession(int level, int pos) {
    // BIT MAanipulation - O(1) : T.C. & S.C.
        // return (Integer.bitCount(pos - 1) % 2 == 0) ? "Engineer": "Doctor";
        
        
    // Recursive --> O(log(pos)) : T.C. & S.C.
        if (pos == 1) {
            return "Engineer";
        }
        
        if (profession(level - 1, (pos + 1) / 2).equals("Engineer")) {
            
            if (pos % 2 == 1) {
                return "Engineer";
            } else {
                return "Doctor";
            }
            
        } else { // Doctor case
            
            if (pos % 2 == 1) {
                return "Doctor";
            } else {
                return "Engineer";    
            }
            
        }
    }
}