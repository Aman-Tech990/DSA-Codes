class Solution {
    int maxSubarraySum(int[] arr) {
        // Code here
        int n = arr.length;
        int currSum = 0, maxSum = Integer.MIN_VALUE;
        for (int i=0; i<n; i++) {
            currSum += arr[i];
            maxSum = Math.max(maxSum, currSum);
            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
}
