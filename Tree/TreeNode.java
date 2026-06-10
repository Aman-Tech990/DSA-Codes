/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Pair {
    TreeNode node;
    int idx;
    public Pair(TreeNode node, int idx) {
        this.node = node;
        this.idx = idx;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        
        int maxWidth = 0;
        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root, 0));

        while (!q.isEmpty()) {
            int size = q.size();
            int mini = q.peek().idx;
            int first = 0, last = 0;

            for (int i=0; i<size; i++) {
                Pair pair = q.poll();
                TreeNode node = pair.node;
                int idx = pair.idx - mini; // to prevent overflow

                if (i == 0) first = idx;
                if (i == size-1) last = idx;

                if (node.left != null) {
                    q.offer(new Pair(node.left, 2 * idx + 1));
                }

                if (node.right != null) {
                    q.offer(new Pair(node.right, 2 * idx + 2));
                }
            }
            
            maxWidth = Math.max(maxWidth, last - first + 1);
        }

        return maxWidth;
    }
}


