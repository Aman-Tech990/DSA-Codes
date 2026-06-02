class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n = landStartTime.length;
        int m = waterStartTime.length;
        int mini = Integer.MAX_VALUE;

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {
                int landCost = landStartTime[i] + landDuration[i];
                int waterCost = waterStartTime[j] + waterDuration[j];

                int case1 = landCost + Math.max(0, waterStartTime[j] - landCost) + waterDuration[j];
                int case2 = waterCost + Math.max(0, landStartTime[i] - waterCost) + landDuration[i];

                mini = Math.min(mini, Math.min(case1, case2));
            }
        }

        return mini;
    }
}

