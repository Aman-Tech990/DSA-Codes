class Pair {
    long totalNumbers;
    long totalWaveScore;
    public Pair(long totalNumbers, long totalWaveScore) {
        this.totalNumbers = totalNumbers;
        this.totalWaveScore = totalWaveScore;
    }
}

class Solution {

    String s;
    int n;

    Long[][][] dpTotalNumbers = new Long[17][10][10];
    Long[][][] dpTotalWaviness = new Long[17][10][10];

    private Pair solve(int curr, int prev2, int prev, boolean isLimitedWithActual, boolean isLeadingZero) {
        if (curr == n) {
            return new Pair(1, 0);
        }

        if (!isLimitedWithActual && !isLeadingZero && prev2 >= 0 && prev >= 0) {
            if (dpTotalNumbers[curr][prev2][prev] != null && dpTotalWaviness[curr][prev2][prev] != null) {
                return new Pair(dpTotalNumbers[curr][prev2][prev], dpTotalWaviness[curr][prev2][prev]);
            }
        }

        long totalNumbers = 0L;
        long totalWaveScore = 0L;

        int limitDigit = isLimitedWithActual ? (s.charAt(curr) - '0') : 9;

        for (int digit=0; digit<=limitDigit; digit++) {
            boolean newLeadingZero = isLeadingZero && (digit == 0);

            int newPrev2 = prev;
            int newPrev = newLeadingZero ? -1 : digit;

            Pair p = solve(curr+1, newPrev2, newPrev, isLimitedWithActual && (digit == limitDigit), newLeadingZero);

            long remainTotalNumbers = p.totalNumbers;
            long remainTotalWaveScore = p.totalWaveScore;

            if (!newLeadingZero && prev2 >= 0 && prev >= 0) {
                boolean isPeak = (prev2 < prev) && (prev > digit);
                boolean isValley = (prev2 > prev) && (prev < digit);

                if (isPeak || isValley) {
                    totalWaveScore += remainTotalNumbers;

                }
            }

            totalNumbers += remainTotalNumbers;
            totalWaveScore += remainTotalWaveScore;
        }

        if (!isLimitedWithActual && !isLeadingZero && prev2 >= 0 && prev >= 0) {
            dpTotalNumbers[curr][prev2][prev] = totalNumbers;
            dpTotalWaviness[curr][prev2][prev] = totalWaveScore;
        }

        return new Pair(totalNumbers, totalWaveScore);
    }

    private long func(long num) {
        if (num < 100) {
            return 0L;
        }

        dpTotalNumbers = new Long[16][10][10];
        dpTotalWaviness = new Long[16][10][10];

        s = Long.toString(num);
        n = s.length();

        Pair p = solve(0, -1, -1, true, true);

        return p.totalWaveScore;
    } 

    public long totalWaviness(long num1, long num2) {
        return func(num2) - func(num1 - 1);
    }
}