class Solution {

    private int getMax(int[] piles) {
        int maxi = Integer.MIN_VALUE;

        for (int el: piles) {
            maxi = Math.max(maxi, el);
        }

        return maxi;
    }

    private int getHours(int[] piles, int hour) {
        int totalHour = 0;
        int n = piles.length;

        for (int i=0; i<n; i++) {
            totalHour += Math.ceil((double)piles[i] / (double)hour);
        }

        return totalHour;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = getMax(piles);
        int ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int totalHours = getHours(piles, mid);
            if (totalHours <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        } 

        return ans;
    }
}