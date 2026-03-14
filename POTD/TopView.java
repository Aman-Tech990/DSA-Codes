class Pair {
    int hd;
    Node node;
    
    public Pair(int hd, Node node) {
        this.hd = hd;
        this.node = node;
    }    
}

class Solution {
    public ArrayList<Integer> topView(Node root) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        if (root == null) return result;
        HashMap<Integer, Integer> map = new HashMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(0, root));
        
        int minH = 0, maxH = 0;
        
        while (!q.isEmpty()) {
            Pair p = q.poll();
            int hd = p.hd;
            Node node = p.node;
            
            if (!map.containsKey(hd)) {
                map.put(hd, node.data);
            }
            
            minH = Math.min(minH, hd);
            maxH = Math.max(maxH, hd);
            
            if (node.left != null) {
                q.add(new Pair(hd-1, node.left));
            }
            
            if (node.right != null) {
                q.add(new Pair(hd+1, node.right));
            }
        }
        
        for (int i=minH; i<=maxH; i++) {
            result.add(map.get(i));
        }
        
        return result;
    }
}