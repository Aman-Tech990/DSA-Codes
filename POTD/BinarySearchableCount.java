class Solution {
    public int binarySearchable(int[] arr) {
        int n = arr.length, count = 0;
        
        for (int i=0; i<n; i++) {
            int x = arr[i];
            
            int low = 0;
            int high = n-1;
            
            while (low <= high) {
                int mid = low + (high - low) / 2;
                
                if (arr[mid] == x) {
                    count++;
                    break;
                } else if (arr[mid] < x) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        
        return count;

    }
}