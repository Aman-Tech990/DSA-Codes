// Merge Overlapping Intervals

class Solution {
    public ArrayList<int[]> mergeOverlap(int[][] arr) {
        // Code here
        Arrays.sort(arr, (a,b) -> a[0] - b[0]);
        int n = arr.length;
        ArrayList<int[]> res = new ArrayList<>();
        int[] curr = new int[2];
        curr[0] = arr[0][0];
        curr[1] = arr[0][1];
        
        for (int i = 1; i<n; i++) {
            if (curr[1] >= arr[i][0]) {
                curr[0] = Math.min(curr[0], arr[i][0]);
                curr[1] = Math.max(curr[1], arr[i][1]);
            } else {
                res.add(curr);
                curr = new int[]{arr[i][0], arr[i][1]};
            }
        }
        
        res.add(curr);
        return res;
    }
}