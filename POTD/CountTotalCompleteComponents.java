class Disjoint {
    List<Integer> parent;
    List<Integer> rank;
    List<Integer> size;
    public Disjoint(int n) {
        parent = new ArrayList<>();
        rank = new ArrayList<>();
        size = new ArrayList<>();
        for (int i=0; i<n; i++) {
            parent.add(i);
            rank.add(0);
            size.add(1);
        }
    }

    public int findUltParent(int node) {
        if (parent.get(node) == node) {
            return node;
        }
        
        int ultPar = findUltParent(parent.get(node));
        parent.set(node, ultPar);
        return ultPar;
    }

    public void unionByRank(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv) return;

        if (rank.get(pu) < rank.get(pv)) {
            parent.set(pu, pv);
        } else if (rank.get(pv) < rank.get(pu)) {
            parent.set(pv, pu);
        } else {
            parent.set(pu, pv);
            rank.set(pv, rank.get(pv) + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv) return;

        if (size.get(pu) < size.get(pv)) {
            parent.set(pu, pv);
            size.set(pv, size.get(pv) + size.get(pu));
        } else {
            parent.set(pv, pu);
            size.set(pu, size.get(pu) + size.get(pv));
        }
    }

}

class Solution {

    private int v, e;

    private void dfs(int node, List<List<Integer>> adj, boolean[] vis) {
        vis[node] = true;
        v += 1;
        e += adj.get(node).size();

        for (int neigh: adj.get(node)) {
            if (!vis[neigh]) {
                dfs(neigh, adj, vis);
            }
        }
    }

    private void bfs(int node, List<List<Integer>> adj, boolean[] vis) {
        vis[node] = true;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(node);

        while (!q.isEmpty()) {
            int curr = q.poll();
            v++;
            e += adj.get(curr).size();

            for (int neigh: adj.get(curr)) {
                if (!vis[neigh]) {
                    vis[neigh] = true;
                    q.offer(neigh);
                }
            }
        }
    }

    public int countCompleteComponents(int n, int[][] edges) {
        Disjoint ds = new Disjoint(n);

        List<List<Integer>> adj = new ArrayList<>();
        for (int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e: edges) {
            int u = e[0];
            int v = e[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for (int i=0; i<n; i++) {
            for (int neigh: adj.get(i)) {
                ds.unionBySize(i, neigh);
            }
        }

        // boolean[] vis = new boolean[n];
        // int count = 0;

        // for (int i=0; i<n; i++) {
        //     if (!vis[i]) {
        //         v = 0;
        //         e = 0;
        //         bfs(i, adj, vis);

        //         if ((v * (v-1)) == e) {
        //             count++;
        //         }
        //     }
        // }

        // return count;

        // Calculating edge count
        Map<Integer, Integer> edgeCount = new HashMap<>();
        for (int[] e: edges) {
            int u = e[0];
            int v = e[1];

            int root = ds.findUltParent(u);
            edgeCount.put(root, edgeCount.getOrDefault(root, 0) + 1);
        }

        // Computing the total number
        int count = 0;
        for (int i=0; i<n; i++) {
            if (ds.findUltParent(i) == i) {
                int v = ds.size.get(i);
                int e = edgeCount.getOrDefault(i, 0);

                if ((v * (v-1) / 2) == e) {
                    count++;
                }
            }
        }

        return count;
    }
}