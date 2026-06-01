class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int minCost = 0, n = cost.length;

        for (int i=n-1, cnt = 1; i>=0; i--, cnt++) {
            if (cnt % 3 == 0) {
                continue;
            }
            minCost += cost[i];
        }

        return minCost;    
    }
}