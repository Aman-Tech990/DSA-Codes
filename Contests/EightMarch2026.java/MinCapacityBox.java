class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int minCap = Integer.MAX_VALUE, minIdx = 0, n = capacity.length;
        for (int i=0; i<n; i++) {
            if (capacity[i] >= itemSize) {
                if (capacity[i] < minCap) {
                    minCap = capacity[i];
                    minIdx = i;
                }
            }
        }

        return minCap == Integer.MAX_VALUE ? -1 : minIdx;
    }
}