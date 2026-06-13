class Solution {

    private int n;
    private int cols;
    private final int MOD = 1_000_000_007;
    private int[] depth;
    private ArrayList<ArrayList<Integer>> adj;
    private int[][] ancestor;
    
    private void dfs(int node, int parent) {
        ancestor[node][0] = parent;

        for (int neigh: adj.get(node)) {
            if (neigh == parent) continue;

            depth[neigh] = depth[node] + 1;
            dfs(neigh, node);
        }
    }

    private void buildAncestor() {
        for (int j=1; j<cols; j++) {
            for (int node=0; node<n; node++) {
                int par = ancestor[node][j-1];
                if (par != -1) {
                    ancestor[node][j] = ancestor[par][j-1];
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

        int k = depth[u] - depth[v];
        
        for (int j=0; j<cols && u != -1; j++) {
            if ((k & (1 << j)) != 0) {
                u = ancestor[u][j];
            }
        }

        if (u == v) {
            return u;
        } 

        for (int j=cols-1; j>=0; j--) {
            if (ancestor[u][j] != -1 && ancestor[u][j] != ancestor[v][j]) {
                u = ancestor[u][j];
                v = ancestor[v][j];
            }
        }

        return ancestor[u][0];
    }


    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {
        n = edges.length + 1;
        cols = (int)(Math.log(n) / Math.log(2)) + 1;

        adj = new ArrayList<>();
        for (int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e: edges) {
            int u = e[0] - 1;
            int v = e[1] - 1;

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        ancestor = new int[n][cols];
        for (int[] row: ancestor) {
            Arrays.fill(row, -1);
        }

        depth = new int[n];
        dfs(0, -1);
        buildAncestor();

        // Precompute the power of 2
        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int i=1; i<n; i++) {
            pow2[i] = (int)((1L * 2 * pow2[i-1]) % MOD);
        }


        int[] res = new int[queries.length];
        int idx = 0;

        for (int[] q: queries) {
            int u = q[0] - 1;
            int v = q[1] - 1;

            int lca = findLCA(u, v);
            int d = depth[u] + depth[v] - 2 * depth[lca];

            if (d == 0) {
                res[idx++] = 0;
            } else {
                res[idx++] = pow2[d-1];
            }
        }

        return res;
    }
}