class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        int[] freqOdd = new int[100001];
        int[] freqEven = new int[100001];

        int evenMax = 0;
        int evenMaxFreq = 0;
        int evenSecondMax = 0;
        int evenSecondMaxFreq = 0;

        for (int i=0; i<n; i+=2) {
            freqEven[nums[i]]++;
        }

        for (int i=0; i<100001; i++) {
            if (freqEven[i] > evenMaxFreq) {
                evenMaxFreq = freqEven[i];
                evenMax = i;
            }
        }

        for (int i=0; i<100001; i++) {
            if (freqEven[i] > evenSecondMaxFreq && i != evenMax) {
                evenSecondMaxFreq = freqEven[i];
                evenSecondMax = i;
            }
        }

        int oddMax = 0;
        int oddMaxFreq = 0;
        int oddSecondMax = 0;
        int oddSecondMaxFreq = 0;

        for (int i=1; i<n; i+=2) {
            freqOdd[nums[i]]++;
        }

        for (int i=0; i<100001; i++) {
            if (freqOdd[i] > oddMaxFreq) {
                oddMaxFreq = freqOdd[i];
                oddMax = i;
            }
        }

        for (int i=0; i<100001; i++) {
            if (freqOdd[i] > oddSecondMaxFreq && i != oddMax) {
                oddSecondMaxFreq = freqOdd[i];
                oddSecondMax = i;
            }
        }

        if (evenMax != oddMax) {
            return (n - evenMaxFreq - oddMaxFreq);
        } 
        else {
            return Math.min(
                (n - evenMaxFreq - oddSecondMaxFreq),
                (n - evenSecondMaxFreq - oddMaxFreq)
            );
        }
    }
}