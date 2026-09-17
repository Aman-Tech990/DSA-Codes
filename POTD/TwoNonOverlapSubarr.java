class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;

        int[] minIdxLen = new int[n];
        Arrays.fill(minIdxLen, Integer.MAX_VALUE);

        int res = Integer.MAX_VALUE;
        int bestMinLen = Integer.MAX_VALUE;

        int j = 0, i = 0, currSum = 0;
        while (j < n) {
            currSum += arr[j];

            while (i < j && currSum > target) {
                currSum -= arr[i++];
            }

            if (currSum == target) {
                int len = j-i+1;

                if (i > 0 && minIdxLen[i-1] != Integer.MAX_VALUE) {
                    res = Math.min(res, len + minIdxLen[i-1]);
                }

                bestMinLen = Math.min(bestMinLen, len);
            }

            minIdxLen[j] = bestMinLen;
            j++;
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }
}