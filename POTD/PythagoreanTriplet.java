class Solution {
    boolean pythagoreanTriplet(int[] arr) {
        // code here
        Set<Integer> set = new HashSet<>();
        for (int num: arr) {
            set.add(num*num);
        }
        
        for (int a: set) {
            
            for (int b: set) {
                
                if (a != b) {
                    
                    if (set.contains(a+b)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
        
    }
}