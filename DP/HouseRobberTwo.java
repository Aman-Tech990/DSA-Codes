class Solution {

    public int getMax(List<Integer> nums) {
        int prev2 = 0, prev = nums.get(0);
        for (int i=1; i<nums.size(); i++) {
            int rob = nums.get(i) + prev2;
            int notRob = prev;
            int curr = Math.max(rob, notRob);
            prev2 = prev;
            prev = curr;
        } 
        return prev;
    }

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];

        List<Integer> firstIncLastExc = new ArrayList<>();
        List<Integer> lastIncFirstExc = new ArrayList<>();
        for (int i=0; i<n; i++) {
            if (i != 0) lastIncFirstExc.add(nums[i]); 
            if (i != n-1) firstIncLastExc.add(nums[i]); 
        }

        return Math.max(getMax(lastIncFirstExc), getMax(firstIncLastExc));
    }
}