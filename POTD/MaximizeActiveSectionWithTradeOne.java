class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int n = s.length();

        int activeCount = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '1') {
                activeCount++;
            }
        }

        ArrayList<Integer> inactiveCount = new ArrayList<>();
        int i = 0;
        while (i < n) {
            char ch = s.charAt(i);
            if (ch == '0') {
                int start = i;
                while (i < n && s.charAt(i) == '0') {
                    i++;
                }
                inactiveCount.add(i - start);
            } else {
                i++;
            }
        }

        int maxPairSum = 0, len = inactiveCount.size();
        for (int j = 1; j < len; j++) {
            maxPairSum = Math.max(maxPairSum, inactiveCount.get(j) + inactiveCount.get(j - 1));
        }

        return maxPairSum + activeCount;
    }
}