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
class Solution {
    // ++++++++++++++++++++ DFS Appraoch +++++++++++++++++++++++
    private void dfs(TreeNode root, int val, int depth, int currDepth) {
        if (root == null) {
            return;
        }

        if (currDepth == depth - 1) {
            TreeNode prevLeft = root.left;
            TreeNode prevRight = root.right;

            root.left = new TreeNode(val);
            root.right = new TreeNode(val);

            root.left.left = prevLeft;
            root.right.right = prevRight;
            return;
        }

        dfs(root.left, val, depth, currDepth+1);
        dfs(root.right, val, depth, currDepth+1);
    }

    public TreeNode addOneRow(TreeNode root, int val, int depth) {
    // +++++++++++++++++++++ BFS Approach ++++++++++++++++++++++
        if (root == null) {
            return null;
        }

        // Corner Case
        if (depth == 1) {
            TreeNode newRoot = new TreeNode(val);
            newRoot.left = root;
            return newRoot;
        }

        int level = 1;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();

            if (level == depth - 1) {
                
                for (int i=0; i<size; i++) {
                    TreeNode curr = q.poll();

                    TreeNode prevLeft = curr.left;
                    TreeNode prevRight = curr.right;

                    curr.left = new TreeNode(val);
                    curr.right = new TreeNode(val);

                    curr.left.left = prevLeft;
                    curr.right.right = prevRight;
                }

                break;
            }

            for (int i=0; i<size; i++) {
                TreeNode curr = q.poll();

                if (curr.left != null) {
                    q.offer(curr.left);
                }

                if (curr.right != null) {
                    q.offer(curr.right);
                }
            }

            level++;
        }

        return root;
    }
}