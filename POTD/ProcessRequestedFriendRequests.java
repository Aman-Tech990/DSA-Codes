class Solution {

    class Disjoint {
        int n;
        public int[] parent;
        public int[] size;
        public int[] rank;

        public Disjoint(int n) {
            this.n = n;
            this.parent = new int[n];
            this.rank = new int[n];
            this.size = new int[n];

            for (int i=0; i<n; i++) {
                parent[i] = i;
                rank[i] = 0;
                size[i] = 1;
            }
        }

        public int findUltParent(int node) {
            if (parent[node] == node) {
                return node;
            }

            int ultPar = findUltParent(parent[node]);
            parent[node] = ultPar;
            return ultPar;
        }

        public void unionBySize(int u, int v) {
            int pu = findUltParent(u);
            int pv = findUltParent(v);

            if (pu == pv) return;

            if (size[pu] < size[pv]) {
                parent[pu] = pv;
                size[pv] += size[pu];
            } else {
                parent[pv] = pu;
                size[pu] += size[pv];
            }
        }

        public void unionByRank(int u, int v) {
            int pu = findUltParent(u);
            int pv = findUltParent(v);

            if (pu == pv) return;

            if (rank[pu] < rank[pv]) {
                parent[pu] = pv;
            } else if (rank[pu] > rank[pv]) {
                parent[pv] = pu;
            } else {
                parent[pu] = pv;
                rank[pv] += 1;
            }
        }

    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        Disjoint ds = new Disjoint(n);
        boolean[] res = new boolean[requests.length];

        for (int i=0; i<requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = ds.findUltParent(u);
            int rootV = ds.findUltParent(v);

            boolean canBeFriends = true;

            if (rootU != rootV) {
                for (int[] rest: restrictions) {
                    int rootX = ds.findUltParent(rest[0]);
                    int rootY = ds.findUltParent(rest[1]);

                    if ((rootU == rootX && rootV == rootY) || (rootU == rootY && rootV == rootX)) {
                        canBeFriends = false;
                        break;
                    }
                }
            }

            if (canBeFriends) {
                ds.unionBySize(u, v);
            }

            res[i] = canBeFriends;
        }

        return res;
    }
}