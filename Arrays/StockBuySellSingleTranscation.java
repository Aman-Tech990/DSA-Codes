// Single Transaction
class Solution {
    int stockBuySell(int arr[]) {
        // code here
        int n = arr.length, buyStk = arr[0], maxProfit = Integer.MIN_VALUE;
        for (int i=1; i<n; i++) {
            maxProfit = Math.max(maxProfit, arr[i] - buyStk);
            buyStk = Math.min(buyStk, arr[i]);
        }
        return maxProfit == Integer.MIN_VALUE ? 0 : maxProfit;
    }
}
