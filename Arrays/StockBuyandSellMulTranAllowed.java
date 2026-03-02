// Can buy as many times as possible

class Solution {
    int stockBuySell(int arr[]) {
        // code here
        int n = arr.length, totalProfit = 0;
        for (int i=1; i<n; i++) {
            if(arr[i] > arr[i-1]) {
                totalProfit += (arr[i] - arr[i-1]);
            }
        }
        return totalProfit;
    }
}
