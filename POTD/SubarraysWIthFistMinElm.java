class Solution {
    public int countSubarrays(int[] arr) {
        // Stack Approach --> Extra Space
        int n = arr.length;
        long ans = 0;
        
        Stack<Integer> stk = new Stack<>();
        
        for (int i=0; i<n; i++) {
            
            while (!stk.isEmpty() && arr[stk.peek()] > arr[i]) {
                int idx = stk.pop();
                ans += i - idx;
            }
            
            stk.push(i);
        }
        
        while (!stk.isEmpty()) {
            int idx = stk.pop();
            ans += n - idx;
        }
        
        return (int)ans;
        
    }
}
