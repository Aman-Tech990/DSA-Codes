class Solution {
    
    // private static int largestRectangleArea(int[] heights) {
    //     int n = heights.length, maxArea = 0;
    //     int[] nsr = new int[n];
    //     int[] nsl = new int[n];
    //     Deque<Integer> s = new ArrayDeque<>();

    //     // Next Smaller Right
    //     int k = n-1;
    //     for (int i=n-1; i>=0; i--) {
    //         while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
    //             s.pop();
    //         }
    //         if (s.isEmpty()) {
    //             nsr[i] = n;
    //         } else {
    //             nsr[i] = s.peek();
    //         }
    //         s.push(i);
    //     }

    //     // Next Smaller Left
    //     s.clear();
    //     for (int i=0; i<n; i++) {
    //         while (!s.isEmpty() && heights[s.peek()] >= heights[i]) {
    //             s.pop();
    //         }
    //         if (s.isEmpty()) {
    //             nsl[i] = -1;
    //         } else {
    //             nsl[i] = s.peek();
    //         }
    //         s.push(i);
    //     }

    //     // Area calculation
    //     for (int i=0; i<n; i++) {
    //         int width = nsr[i] - nsl[i] - 1;
    //         int area = heights[i] * width;
    //         maxArea = Math.max(maxArea, area);
    //     }

    //     return maxArea;
    // }

    private static int largestRectangleArea(int[] heights) {

        int n = heights.length;
        Deque<Integer> st = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {

            int currHeight = (i == n) ? 0 : heights[i];

            while (!st.isEmpty() && heights[st.peek()] > currHeight) {

                int height = heights[st.pop()];

                int right = i;
                int left = st.isEmpty() ? -1 : st.peek();

                int width = right - left - 1;

                maxArea = Math.max(maxArea, height * width);
            }

            st.push(i);
        }

        return maxArea;
    }
    
    
    static int maxArea(int mat[][]) {
    // T.C. :- O(n * (m + n)) || S.C. :- O(n)
        int n = mat.length, m = mat[0].length, maxArea = 0;
        int[] heights = new int[m];
        
        for (int i=0; i<n; i++) {
            
            for (int j=0; j<m; j++) {
                if (mat[i][j] == 1) heights[j]++;
                else heights[j] = 0;
            }
            
            int area = largestRectangleArea(heights);
            maxArea = Math.max(maxArea, area);
            
        }
        
        return maxArea;
    }
}