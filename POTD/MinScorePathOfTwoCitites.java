class Pair {
    int node;
    int dist;
    public Pair(int node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

class Solution {

    private int result = Integer.MAX_VALUE;

    private void dfs(int node, int n, List<List<Pair>> adj, boolean[] vis) {
        vis[node] = true;

        for (Pair p: adj.get(node)) {
            int neigh = p.node;
            int dist = p.dist;
            result = Math.min(result, dist);

            if (!vis[neigh]) {
                dfs(neigh, n, adj, vis);
            }
        }
    }

    public int minScore(int n, int[][] roads) {
        boolean[] vis = new boolean[n+1];
        List<List<Pair>> adj = new ArrayList<>();
        for (int i=0; i<=n; i++) {
            adj.add(new ArrayList<>());
        }    

        for (int[] r: roads) {
            int u = r[0];
            int v = r[1];
            int dist = r[2];

            adj.get(u).add(new Pair(v, dist));
            adj.get(v).add(new Pair(u, dist));
        }

        dfs(1, n, adj, vis);
        return result;
    }
}