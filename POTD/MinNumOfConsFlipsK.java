class Solution {
    public int minKBitFlips(int[] nums, int k) {
        // 0(n) Space Complexity approach
        // int n = nums.length, currentFlips = 0, totalFlips = 0;

        // boolean[] flipped = new boolean[n];
        // for (int i=0; i<n; i++) {
        //     if (i >= k && flipped[i-k]) {
        //         currentFlips--;
        //     }

        //     if (currentFlips % 2 == nums[i]) {
                                                                                                                                                                                        
        //         if (i + k > n) {
        //             return -1;
        //         }
                
        //         currentFlips++;
        //         totalFlips++;
        //         flipped[i] = true;
        //     }
        // }
        // return totalFlips;
// -------------------------------------------------------------------------------
        // O(1) S.C. Approach But not preferable in interviews due to chaning given input
        // int n = nums.length, currentFlips = 0, totalFlips = 0;

        // boolean[] flipped = new boolean[n];
        // for (int i=0; i<n; i++) {
        //     if (i >= k && nums[i-k] == 2) {
        //         currentFlips--;
        //     }

        //     if (currentFlips % 2 == nums[i]) {

        //         if (i + k > n) {
        //             return -1;
        //         }
                
        //         currentFlips++;
        //         totalFlips++;
        //         nums[i] = 2;
        //     }
        // }
        // return totalFlips;
// -------------------------------------------------------------------------------
        // O(K) S.C. Approach using Deque
        int n = nums.length, currentFlips = 0, totalFlips = 0;

        Deque<Integer> dq = new LinkedList<>();
        for (int i=0; i<n; i++) {
            if (dq.size() == k) {
                currentFlips -= dq.pollFirst();
            }

            if ((currentFlips % 2) == nums[i]) {

                if (i + k > n) {
                    return -1;
                }
                
                currentFlips++;
                totalFlips++;
                dq.addLast(1);
            } else {
                dq.addLast(0);
            }
        }
        return totalFlips;
    }
}
                                                                                                                                                                                     