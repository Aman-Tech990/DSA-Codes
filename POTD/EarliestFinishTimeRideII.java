class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n = landStartTime.length;
        int m = waterStartTime.length;

        int landMini = Integer.MAX_VALUE, waterMini = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            landMini = Math.min(landMini, landStartTime[i] + landDuration[i]);
        }

        for (int i = 0; i < m; i++) {
            waterMini = Math.min(waterMini, waterStartTime[i] + waterDuration[i]);
        }

        if (landMini == Integer.MAX_VALUE || waterMini == Integer.MAX_VALUE) {
            return -1;
        }

        int mini = Integer.MAX_VALUE;

        // Case-1 : Land --> Water
        for (int i = 0; i < m; i++) {
            int waitTime = Math.max(0, waterStartTime[i] - landMini);
            mini = Math.min(mini, landMini + waitTime + waterDuration[i]);
        }

        // Case - 2 : Water --> Land
        for (int i = 0; i < n; i++) {
            int waitTime = Math.max(0, landStartTime[i] - waterMini);
            mini = Math.min(mini, waterMini + waitTime + Duration[i]);
        }

        return mini;
    }
}