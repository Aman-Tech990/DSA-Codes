class Solution {
    // // Binary Search on answer Approach
    // private boolean isPossible(int[][] tasks, long mid) {
    //     for (int[] task: tasks) {
    //         int actual = task[0];
    //         int minimum = task[1];

    //         if (minimum > mid) {
    //             return false;
    //         }

    //         mid -= actual;
    //     }

    //     return true;
    // }

    public int minimumEffort(int[][] tasks) {
        // // Binary Search on answer Approach
        // int n = tasks.length;
        // long maxi = (int)(1e9);
        
        // Arrays.sort(tasks, (a,b) -> {
        //     int diff1 = a[1] - a[0];
        //     int diff2 = b[1] - b[0];
        //     return diff2 - diff1;
        // });

        // if (!isPossible(tasks, maxi)) {
        //     return -1;
        // }

        // long left = 0;
        // long right = maxi;
        // int ans = -1;

        // while (left <= right) {
        //     long mid = left + (right - left) / 2;
        //     if (isPossible(tasks, mid)) {
        //         ans = (int)mid;
        //         right = mid-1;
        //     } else {
        //         left = mid+1;
        //     }
        // }

        // return ans;

        // ++++++++++++++++++++++ GRREDY SOLN +++++++++++++++++++++++++
        int n = tasks.length;
        Arrays.sort(tasks, (a,b) -> {
            int diff1 = a[1] - a[0];
            int diff2 = b[1] - b[0];
            return diff2 - diff1;
        });

        int energy = 0;
        int current = 0;

        for (int[] task: tasks) {
            int actual = task[0];
            int minimum = task[1];
            
            if (current < minimum) {
                energy += (minimum - current);
                current = minimum;
            }

            current -= actual;
        }

        return energy;
    }
}