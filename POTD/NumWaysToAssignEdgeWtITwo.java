class Solution {

    private int n;
    private int cols;
    private final int MOD = 1_000_000_007;
    private ArrayList<ArrayList<Integer>> adj;
    private int[][] ancestor;
    private int[] depth;

    private void dfs(int node, int parent) {
        ancestor[node][0] = parent;

        for (int neigh : adj.get(node)) {
            if (neigh == parent)
                continue;

            depth[neigh] = depth[node] + 1;
            dfs(neigh, node);
        }
    }

    private void buildAncestor() {
        for (int j = 1; j < cols; j++) {
            for (int node = 1; node <= n; node++) {
                int par = ancestor[node][j - 1];
                if (par != -1) {
                    ancestor[node][j] = ancestor[par][j - 1];
                } else {
                    ancestor[node][j] = -1;
                }
            }
        }
    }

    private int findLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            // swap u, v
            int temp = u;
            u = v;
            v = temp;
        }

        // Jump to K ancestor above to maintain same level
        int k = depth[u] - depth[v];
        for (int j = 0; j < cols; j++) {
            if ((k & (1 << j)) != 0) {
                u = ancestor[u][j];
            }
        }

        // In case in same path
        if (u == v) {
            return u;
        }

        // Compute LCA via binary lifting
        for (int j = cols - 1; j >= 0; j--) {
            if (ancestor[u][j] != -1 && ancestor[u][j] != ancestor[v][j]) {
                u = ancestor[u][j];
                v = ancestor[v][j];
            }
        }

        return ancestor[u][0];
    }

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        n = edges.length + 1;
        cols = (int) (Math.log(n) / Math.log(2)) + 1;

        // Initialize Adj
        adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Initialize ancestor
        ancestor = new int[n + 1][cols];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(ancestor[i], -1);
        }

        // Building adj list (graph)
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        depth = new int[n + 1];
        dfs(1, -1);
        buildAncestor();

        // Precompute Power of 2
        int[] pow2 = new int[n + 1];
        pow2[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow2[i] = (int) ((1L * 2 * pow2[i - 1]) % MOD);
        }

        int[] res = new int[queries.length];
        int i = 0;
        for (int[] q : queries) {
            int u = q[0];
            int v = q[1];

            int lca = findLCA(u, v);
            int d = depth[u] + depth[v] - 2 * depth[lca];

            if (d == 0) {
                res[i++] = 0;
            } else {
                res[i++] = pow2[d - 1];
            }

        }

        return res;

    }
}