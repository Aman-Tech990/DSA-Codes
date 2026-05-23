class Solution {
    public int toSumTree(Node root) {
        if (root == null) {
            return 0;
        }
        
        int leftSubVal = toSumTree(root.left);
        int rightSubVal = toSumTree(root.right);
        int sum = leftSubVal + rightSubVal;
        
        int val = root.data + sum;
        root.data = sum;
        return val;
    }
}