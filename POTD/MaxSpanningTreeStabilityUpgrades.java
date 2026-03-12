class Disjoint {

    List<Integer> parent = new ArrayList<>();
    List<Integer> rank = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public Disjoint(int n) {
        for (int i = 0; i < n; i++) {
            parent.add(i);
            rank.add(0);
            size.add(1);
        }
    }

    public int findUltParent(int node) {
        if (node == parent.get(node)) {
            return node;
        }

        int ultPar = findUltParent(parent.get(node));
        parent.set(node, ultPar);
        return ultPar;
    }

    public void UnionByRank(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv)
            return;

        if (rank.get(pu) < rank.get(pv)) {
            parent.set(pu, pv);
        } else if (rank.get(pv) < rank.get(pu)) {
            parent.set(pv, pu);
        } else {
            parent.set(pu, pv);
            rank.set(pv, rank.get(pv) + 1);
        }
    }

    public void UnionBySize(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv)
            return;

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

    private boolean check(int n, int[][] edges, int k, int mid) {

        Disjoint ds = new Disjoint(n);
        List<int[]> upgradeCandidate = new ArrayList<>();

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int s = edge[2];
            int m = edge[3];

            if (m == 1) {
                if (s < mid) {
                    return false;
                }
                ds.UnionBySize(u, v);
            } else {
                if (s >= mid) {
                    ds.UnionBySize(u, v);
                } else if (2 * s >= mid) {
                    upgradeCandidate.add(new int[] { u, v });
                }
            }
        }

        for (int[] edge : upgradeCandidate) {
            int u = edge[0];
            int v = edge[1];

            if (ds.findUltParent(u) != ds.findUltParent(v)) {

                if (k <= 0)
                    return false;

                ds.UnionBySize(u, v);
                k--;
            }
        }

        int root = ds.findUltParent(0);
        for (int i = 1; i < n; i++) {
            if (ds.findUltParent(i) != root) {
                return false;
            }
        }
        return true;
    }

    public int maxStability(int n, int[][] edges, int k) {

        Disjoint ds = new Disjoint(n);
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int s = edge[2];
            int m = edge[3];

            if (m == 1) {
                if (ds.findUltParent(u) == ds.findUltParent(v)) {
                    return -1;
                }

                ds.UnionBySize(u, v);
            }
        }

        int l = 1;
        int r = (int) (2 * 1e5);
        int result = -1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (check(n, edges, k, mid)) {
                result = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return result;
    }
}