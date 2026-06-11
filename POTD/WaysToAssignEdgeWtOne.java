class Solution {

    private static final int MOD = 1_000_000_007;
    private int maxDepth = 0;

    private long getPower(long base, long power) {
        if (power == 0) {
            return 1;
        }

        long half = getPower(base, power / 2);

        if ((power & 1) == 0) {
            return (half * half) % MOD;
        }

        return ((half * half) % MOD * base) % MOD;
    }

    private void dfs(int node, int parent, int depth,
                     ArrayList<ArrayList<Integer>> graph) {

        maxDepth = Math.max(maxDepth, depth);

        for (int neigh : graph.get(node)) {
            if (neigh != parent) {
                dfs(neigh, node, depth + 1, graph);
            }
        }
    }

    public int assignEdgeWeights(int[][] edges) {

        int n = edges.length + 1;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        dfs(1, -1, 0, graph);

        return (int) getPower(2, maxDepth - 1);
    }
}