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

class Pair {
    Node node;
    int hd;
        
    public Pair(Node node, int hd) {
        this.node = node;
        this.hd = hd;
    }
}

class Solution {
    public ArrayList<ArrayList<Integer>> verticalOrder(Node root) {
        // code here
        Queue<Pair> q = new ArrayDeque<>();
        Map<Integer, ArrayList<Integer>> map = new TreeMap<>();
        q.offer(new Pair(root, 0));
        
        while (!q.isEmpty()) {
            Pair curr = q.poll();
            Node node = curr.node;
            int hd = curr.hd;
            
            if (map.containsKey(curr.hd)) {
                map.get(curr.hd).add(node.data);
            } else {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(node.data);
                map.put(hd, list);
            }
            
            if (node.left != null) {
                q.offer(new Pair(node.left, hd-1));
            }
            
            if (node.right != null) {
                q.offer(new Pair(node.right, hd+1));
            }
        }
        
        
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for(Map.Entry<Integer, ArrayList<Integer>> it: map.entrySet()) {
            res.add(it.getValue());
        }
        
        return res;
        
    }
}