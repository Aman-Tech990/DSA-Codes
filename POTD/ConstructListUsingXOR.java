class Solution {
    public ArrayList<Integer> constructList(int[][] queries) {
        int n = queries.length;
        int xorVal = 0;
        
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0);
        
        for (int[] q: queries) {
            if (q[0] == 0) {
                list.add(q[1] ^ xorVal);
            } else {
                xorVal ^= q[1];
            }
        }
        

        ArrayList<Integer> res = new ArrayList<>();
        for (int el: list) {
            res.add(el ^ xorVal);
        }
        
        
        Collections.sort(res);
        return res;
    }
}