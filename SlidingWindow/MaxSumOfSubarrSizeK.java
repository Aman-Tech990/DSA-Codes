class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int n = arr.length;
        int left = 0, right = 0;
        long sum = 0, maxSum = 0;
        
        while (right < n) {
            sum += arr[right];
            if (right-left+1 == k) {
                maxSum = Math.max(maxSum, sum);
                sum -= arr[left];
                left++;
            }
            right++;
        }
        return (int)maxSum;
    }
}