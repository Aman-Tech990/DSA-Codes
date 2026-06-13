class Solution {
    // // Memoization --> T.C. :- O(n * n) S.C. :- O(n * n) + O(n)
    // private int getLIS(int idx, int prevIdx, int n, int[] nums, int[][] dp) {
    //     if (idx == n) {
    //         return 0;
    //     }

    //     if (dp[idx][prevIdx+1] != -1) {
    //         return dp[idx][prevIdx+1];
    //     }

    //     int len = getLIS(idx+1, prevIdx, n, nums, dp);
    //     if (prevIdx == -1 || nums[idx] > nums[prevIdx]) {
    //         len = Math.max(len, 1 + getLIS(idx+1, idx, n, nums, dp));
    //     }

    //     return dp[idx][prevIdx+1] = len;
    // }

    // ++++++++++++++++++++++++++++ Binary Search Appraoch +++++++++++++++++++++++++
    private int lowerBound(ArrayList<Integer> list, int tar) {
        int low = 0, high = list.size() - 1;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            
            if (list.get(mid) >= tar) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public int lengthOfLIS(int[] nums) {
    // // Memoization --> T.C. :- O(n * n) S.C. :- O(n * n) + O(n)
    //     int n = nums.length;
    //     int[][] dp = new int[n][n+1];

    //     for (int[] row: dp) {
    //         Arrays.fill(row, -1);
    //     }

    //     return getLIS(0, -1, n, nums, dp);

    // // Tabulation --> T.C. :- O(n * n) || S.C. :- O(n * n)
    //     int n = nums.length;
    //     int[][] dp = new int[n+1][n+1];

    //     for (int idx=n-1; idx>=0; idx--) {
    //         for (int prevIdx=idx-1; prevIdx >= -1; prevIdx--) {
                
    //             int len = dp[idx+1][prevIdx+1];
    //             if (prevIdx == -1 || nums[idx] > nums[prevIdx]) {
    //                 len = Math.max(len, 1 + dp[idx+1][idx+1]);
    //             }

    //             dp[idx][prevIdx+1] = len;
    //         }
    //     }

    //     return dp[0][-1+1];

    // // Space optimized --> T.C. :- O(n * n) || S.C. :- O(n)
    //     int n = nums.length;
    //     int[] next = new int[n+1];

    //     for (int idx=n-1; idx>=0; idx--) {
    //         int[] curr = new int[n+1];
    //         for (int prevIdx=idx-1; prevIdx >= -1; prevIdx--) {
                
    //             int len = next[prevIdx+1];
    //             if (prevIdx == -1 || nums[idx] > nums[prevIdx]) {
    //                 len = Math.max(len, 1 + next[idx+1]);
    //             }

    //             curr[prevIdx+1] = len;
    //         }

    //         next = curr;
    //     }

    //     return next[-1+1];

    // // ++++++++++++++++++++++++ Tabulatated Approach ++++++++++++++++++++++++++++
    //     int n = nums.length;
    //     int[] dp = new int[n];
        
    //     Arrays.fill(dp, 1);
    //     int maxi = 1;

    //     for (int idx=0; idx<n; idx++) {
    //         for (int prevIdx = 0; prevIdx < idx; prevIdx++) {
                
    //             if (nums[prevIdx] < nums[idx]) {
    //                 dp[idx] = Math.max(1 + dp[prevIdx], dp[idx]);
    //             }

    //         }

    //         maxi = Math.max(maxi, dp[idx]);
    //     }

    //     return maxi;

    // ++++++++++++++++++++++++++++ Binary Search Appraoch +++++++++++++++++++++++++
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
        list.add(nums[0]);

        for (int i=1; i<n; i++) {
            if (nums[i] > list.get(list.size() - 1)) {
                list.add(nums[i]);
            } else {
                int idx = lowerBound(list, nums[i]);
                list.set(idx, nums[i]);
            }
        }

        return list.size();
    }
}