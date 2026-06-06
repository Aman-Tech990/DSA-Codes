class Solution {

    private int getNextJobIdx(int[][] jobs, int low, int currentJobEnd, int n) {
        int high = n - 1, res = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (jobs[mid][0] >= currentJobEnd) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return res; 
    }

    private int getMax(int[][] jobs, int idx, int n, int[] dp) {
        if (idx == -1 || idx >= n) {
            return 0;
        }

        if (dp[idx] != -1) {
            return dp[idx];
        }

        int nextJobIdx = getNextJobIdx(jobs, idx+1, jobs[idx][1], n);

        int take = jobs[idx][2] + getMax(jobs, nextJobIdx, n, dp);
        int skip = getMax(jobs, idx+1, n, dp);

        return dp[idx] = Math.max(take, skip);
    }

    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        
        int[][] jobs = new int[n][3];

        for (int i=0; i<n; i++) {
            jobs[i][0] = startTime[i];
            jobs[i][1] = endTime[i];
            jobs[i][2] = profit[i];
        }

        Arrays.sort(jobs, (a,b) -> Integer.compare(a[0], b[0]));

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return getMax(jobs, 0, n, dp);
    }
}