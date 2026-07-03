class Pair {
    long cost;
    int node;
    public Pair (long cost, int node) {
        this.cost = cost;
        this.node = node;
    }
}

class Solution {

    private boolean check(List<List<Pair>> adj, long mid, int n, long k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Long.compare(a.cost, b.cost));
        long[] res = new long[n];
        Arrays.fill(res, Long.MAX_VALUE);
        res[0] = 0;
        pq.offer(new Pair(0L,0));

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            long cost = curr.cost;
            int node = curr.node;

            if (cost > k) {
                return false;
            }

            if (node == n-1) {
                return true;
            }

            if (res[node] < cost) {
                continue;
            }

            for (Pair p: adj.get(node)) {
                int neigh = p.node;
                long neighCost = p.cost;

                if (neighCost < mid) {
                    continue;
                }

                if (res[node] + neighCost < res[neigh]) {
                    res[neigh] = res[node] + neighCost;
                    pq.offer(new Pair(res[neigh], neigh));
                }
            }
        }

        return false;
    }

    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        long l = Long.MAX_VALUE, r = 0;

        List<List<Pair>> adj = new ArrayList<>();
        for (int i=0; i<n; i++) {
            adj.add(new ArrayList<>());
        }    

        for (int[] e: edges) {
            int u = e[0];
            int v = e[1];
            long cost = 1L * e[2];

            if (!online[u] || !online[v]) {
                continue;
            }

            adj.get(u).add(new Pair(cost, v));
            l = Math.min(l, cost);
            r = Math.max(r, cost);
        }

        if (r == 0 && l == Long.MAX_VALUE) {
            return -1;
        }

        long result = -1;
        while (l <= r) {
            long mid = l + (r-l) / 2;
            if (check(adj, mid, n, k)) {
                result = mid;
                l = mid+1;
            } else {
                r = mid-1;
            }
        }

        return (int)result;

    }
}