class Solution {
    
    void swap(int[] arr, int idx1, int idx2) {
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }
    
    void reverse(int[] arr, int st, int end) {
        while (st < end) {
            swap(arr, st, end);
            st++;
            end--;
        }
    }
    
    public void nextPermutation(int[] arr) {
        // code here
        int n = arr.length, idx = -1;
        
        if (arr == null || n <= 1) return;
        
        for (int i = n-2; i >= 0; i--) {
            if (arr[i] < arr[i+1]) {
                idx = i;
                break;
            }
        }
        
        if (idx == -1) {
            reverse(arr, 0, n-1);
            return;
        }
        
        for (int i = n-1; i >= 0; i--) {
            if (arr[i] > arr[idx]) {
                swap(arr, i, idx);
                break;
            }
        }
        
        reverse(arr, idx+1, n-1);
    }
}