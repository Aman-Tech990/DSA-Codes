class Solution {
    int minToggle(int[] arr) {
        int n = arr.length, zeros = 0;
        int toggles = n;
        
        for (int num: arr) {
            if (num == 0) {
                zeros++;
            }
        }
        
        int z = 0, o = 0;
        for (int i=0; i<=n; i++) {
            int ops = o + (zeros - z);
            toggles = Math.min(toggles, ops);
            if (i < n) {
                if (arr[i] == 0) {
                    z++;
                } else {
                    o++;
                }
            }
        }
        
        return toggles;
    }
}