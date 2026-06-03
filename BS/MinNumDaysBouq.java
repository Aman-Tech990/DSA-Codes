class Solution {

    private int getMin(int[] bloomDay) {
        int mini = Integer.MAX_VALUE;
 
        for (int el: bloomDay) {
            mini = Math.min(mini, el);
        }

        return mini;
    }

    private int getMax(int[] bloomDay) {
        int maxi = Integer.MIN_VALUE;
 
        for (int el: bloomDay) {
            maxi = Math.max(maxi, el);
        }

        return maxi;
    }

    private boolean isPossible(int[] bloomDay, int day, int m, int k) {
        int n = bloomDay.length, cnt = 0, numBouq = 0;

        for (int i=0; i<n; i++) {
            if (bloomDay[i] <= day) {
                cnt++;
            } else {
                numBouq += (cnt / k);
                cnt = 0;
            }
        }

        numBouq += (cnt / k);

        return numBouq >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if ((long)m * k > n) {
            return -1;
        }

        int low = getMin(bloomDay), high = getMax(bloomDay), ans = Integer.MAX_VALUE;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(bloomDay, mid, m, k)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}