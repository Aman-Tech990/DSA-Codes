class Solution {
    
    private static void solve(ArrayList<Integer> res, ArrayList<Integer> current, int start, int n) {
        if (current.size() == n) {
            int num = 0;
            for (int d: current) {
                num = num * 10 + d;
            }
            res.add(num);
            return;
        }
        
        for (int i=start; i<=9; i++) {
            current.add(i);
            solve(res, current, i+1, n);
            current.remove(current.size()-1);
        }
    }
    
    public static ArrayList<Integer> increasingNumbers(int n) {
        ArrayList<Integer> res = new ArrayList<>();
        
        if (n == 1) {
            for (int i=0; i<=9; i++) {
                res.add(i);
            }
            return res;
        }
        
        if (n > 9) {
            return res;
        }
        
        solve(res, new ArrayList<>(), 1, n);
        return res;
    }
}
