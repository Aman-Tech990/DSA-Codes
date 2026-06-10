/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    Map<TreeNode, TreeNode> parent = new HashMap<>();

    private void inorder(TreeNode root) {
        if (root == null) {
            return;
        }

        if (root.left != null) {
            parent.put(root.left, root);
        }
        inorder(root.left);

        if (root.right != null) {
            parent.put(root.right, root);
        }
        inorder(root.right);
    }

    private void bfs(TreeNode root, int k, List<Integer> result) {
        Queue<TreeNode> q = new ArrayDeque<>();
        Set<TreeNode> vis = new HashSet<>();
        
        q.offer(root);
        vis.add(root);
        int level = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            if (level == k) {
                break;
            }

            for (int i=0; i<size; i++) {
                TreeNode node = q.poll();

                if (node.left != null && !vis.contains(node.left)) {
                    q.offer(node.left);
                    vis.add(node.left);
                }

                if (node.right != null && !vis.contains(node.right)) {
                    q.offer(node.right);
                    vis.add(node.right);
                }

                if (parent.containsKey(node) && !vis.contains(parent.get(node))) {
                    q.offer(parent.get(node));
                    vis.add(parent.get(node));
                }

            }

            level++;
        } 

        while (!q.isEmpty()) {
            result.add(q.poll().val);
        }
    }

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if (root == null) {
            return null;
        }

        List<Integer> result = new ArrayList<>();

        inorder(root);
        bfs(target, k, result);
        
        return result;
    }
}