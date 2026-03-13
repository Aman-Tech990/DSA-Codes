class Solution {

    private long findMaxWorkerTime(int[] workersTime) {
        int n = workersTime.length;
        long maxi = workersTime[0];
        for (int i = 1; i < n; i++) {
            maxi = Math.max(maxi, workersTime[i]);
        }
        return maxi;
    }

    private boolean check(int mountainHeight, int[] workerTimes, long mid) {
        int h = 0;
        for (int time : workerTimes) {
            h += (Math.sqrt(2 * mid / time + 0.25) - 0.5);
            if (h >= mountainHeight)
                return true;
        }
        return h >= mountainHeight;
    }

    public long minNumberOfSeconds(int mountainHeight, int[] workersTime) {
        long tMax = findMaxWorkerTime(workersTime);
        long l = 1;
        long r = tMax * ((long) mountainHeight * (mountainHeight + 1) / 2);
        long result = 0;

        while (l <= r) {
            long mid = l + (r - l) / 2;
            if (check(mountainHeight, workersTime, mid)) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return result;
    }
}