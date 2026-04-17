class Solution {

    private int getReverse(int num) {
        int rev = 0;
        while (num != 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }

    public int minMirrorPairDistance(int[] nums) {
        // T.C. --> O(NlogN) S.C. --> O(N)
        Map<Integer, Integer> map = new HashMap<>();
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (map.containsKey(nums[i])) {
                int idx = map.get(nums[i]);
                minDist = Math.min(minDist, i - idx);
            }

            int rev = getReverse(nums[i]);
            map.put(rev, i);
        }

        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}