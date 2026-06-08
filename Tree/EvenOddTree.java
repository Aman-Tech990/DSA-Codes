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
    public boolean isEvenOddTree(TreeNode root) {
        if (root == null) {
            return false;
        }

        int level = 0;
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> list = new ArrayList<>();

            if ((level & 1) == 0) {
                for (int i=0; i<size; i++) {
                    TreeNode node = q.poll();

                    if ((node.val & 1) != 1) {
                        return false;
                    }

                    list.add(node.val);

                    if (i > 0) {
                        if (list.get(i-1) >= list.get(i)) {
                            return false;
                        }
                    }

                    if (node.left != null) {
                        q.offer(node.left);
                    }

                    if (node.right != null) {
                        q.offer(node.right);
                    }
                }

            } else {
                for (int i=0; i<size; i++) {
                    TreeNode node = q.poll();

                    if ((node.val & 1) != 0) {
                        return false;
                    }

                    list.add(node.val);

                    if (i > 0) {
                        if (list.get(i-1) <= list.get(i)) {
                            return false;
                        }
                    }

                    if (node.left != null) {
                        q.offer(node.left);
                    }

                    if (node.right != null) {
                        q.offer(node.right);
                    }
                }
            }

            level++;
        }

        return true;
    }
}