class Solution {

    private boolean isPossible(int idx, int n, int[] arr, boolean[] vis) {
        if (idx >= n || idx < 0) {
            return false;
        }

        if (arr[idx] == 0) {
            return true;
        }

        if (vis[idx]) {
            return false;
        }

        vis[idx] = true;

        boolean left = isPossible(idx - arr[idx], n, arr, vis);
        boolean right = isPossible(idx + arr[idx], n, arr, vis);

        return left || right;
    }

    public boolean canReach(int[] arr, int start) {
        int n = arr.length;
        boolean[] vis = new boolean[n];

        return isPossible(start, n, arr, vis);
    }
}