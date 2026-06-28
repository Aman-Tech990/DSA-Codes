class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);

        int maxi = 1;
        arr[0] = 1;
        for (int i=1; i<n; i++) {
            if (Math.abs(arr[i-1] - arr[i]) > 1) {
                arr[i] = arr[i-1] + 1;
            } 
            maxi = Math.max(maxi, arr[i]);
        }

        return maxi;
    }
}