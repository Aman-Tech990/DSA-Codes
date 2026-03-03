// Shell Sort Concept used
        
class Solution {
    
    private void swapIfGreater(int[] arr1, int[] arr2, int idx1, int idx2) {
        if (arr1[idx1] > arr2[idx2]) {
            int temp = arr1[idx1];
            arr1[idx1] = arr2[idx2];
            arr2[idx2] = temp;
        }
    }
    
    public void mergeArrays(int a[], int b[]) {
        int n = a.length, m = b.length;
        int len = n+m;
        int gap = (len/2) + (len%2);
        
        while (gap > 0) {
            int left = 0;
            int right = left + gap;
            while (right < len) {
                // Case-1 : Left in left arr, right in right array
                if (left < n && right >= n) {
                    swapIfGreater(a, b, left, right-n);
                }
                // Case-2 : Left & Right both in right array
                else if (left >= n) {
                    swapIfGreater(b, b, left-n, right-n);
                } 
                // Case-3: Left & Right both in Left array
                else {
                    swapIfGreater(a, a, left, right);
                }
                left++; right++;
            }
            if (gap == 1) break;
            gap = (gap/2) + (gap%2);
        }
    }
}