/*
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    
    private void solve(Node root, Map<Integer, Integer> map, int currSum, int k, int[] count) {
        if (root == null) return;
        
        currSum += root.data;
        
        if (currSum == k) count[0]++;
        
        if (map.containsKey(currSum-k)) {
            count[0] += map.get(currSum-k);
        }
        
        map.put(currSum, map.getOrDefault(currSum, 0) + 1);
        
        solve(root.left, map, currSum, k, count);
        solve(root.right, map, currSum, k, count);
        
        map.put(currSum, map.get(currSum) - 1);
        
        if (map.get(currSum) == 0) {
            map.remove(currSum);
        }
    }
    
    public int countAllPaths(Node root, int k) {
        // code here
        Map<Integer, Integer> map = new HashMap<>();
        
        int[] count = new int[1];
        
        solve(root, map, 0, k, count);
        
        return count[0];
    }
}