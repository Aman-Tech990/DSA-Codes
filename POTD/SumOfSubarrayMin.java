class Solution {
    
    private int[] nextSmaller(int[] arr) {
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> s = new Stack<>();
        
        for (int i=n-1; i>=0; i--) {
            while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
                s.pop();
            }
            
            nse[i] = s.isEmpty() ? n : s.peek();
            s.push(i);
        }
        return nse;
    }
    
    private int[] prevSmaller(int[] arr) {
        int n = arr.length;
        int[] pse = new int[n];
        Stack<Integer> s = new Stack<>();
        
        for (int i=0; i<n; i++) {
            while (!s.isEmpty() && arr[s.peek()] > arr[i]) {
                s.pop();
            }
            
            pse[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        return pse;
    }
    
    
    public int sumSubMins(int[] arr) {
        // code here
        int n = arr.length;
        long sum = 0;
        int[] pse = prevSmaller(arr); 
        int[] nse = nextSmaller(arr);
        
        for (int i=0; i<n; i++) {
            int left = i - pse[i];
            int right = nse[i] - i;
            sum += (left * right * arr[i]);
        }
        return (int)sum;
    }
}
