class Solution {

    // private boolean solve(int i, int n, String s, int minJump, int maxJump, int[] dp) {
    //     if (i == n-1) {
    //         return true;
    //     }

    //     if (i >= n) {
    //         return false;
    //     }

    //     if (dp[i] != -1) {
    //         return dp[i] == 1 ? true : false;
    //     }

    //     for (int next = i+minJump; next<=Math.min(i+maxJump, n-1); next++) {
    //         if (s.charAt(next) == '0') {
    //             if (solve(next, n, s, minJump, maxJump, dp)) {
    //                 dp[i] = 1;
    //                 return true;
    //             }
    //         }
    //     }

    //     dp[i] = 0;
    //     return false;
    // }

    public boolean canReach(String s, int minJump, int maxJump) {
    // ++++++++ BFS APPRAOCH O(n) ++++++++++++
        int n = s.length();
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        
        q.offer(0);
        visited[0] = true;
        int farthest = 0;

        while (!q.isEmpty()) {
            int i = q.poll();

            if (i == n-1) {
                return true;
            }

            int start = Math.max(i+minJump, farthest+1);
            int end = Math.min(i+maxJump, n-1);

            for (int next=start; next<=end; next++) {
                if (s.charAt(next) == '0' && !visited[next]) {
                    visited[next] = true;
                    q.offer(next);
                }
            }
            
            farthest = Math.max(farthest, end);
        }
    
        return false;

        // // ++++++++ DP APPRAOCH O(n*n) ++++++++++++
        // int n = s.length();
        // int[] dp = new int[n];

        // Arrays.fill(dp, -1);
        
        // return solve(0, n, s, minJump, maxJump, dp);
    }
}