class Disjoint {
    List<Integer> parent = new ArrayList<>();
    List<Integer> rank = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public Disjoint(int n) {
        for (int i=0; i<n; i++) {
            parent.add(i);
            rank.add(0);
            size.add(1);
        }
    }

    public int findUltParent(int node) {
        if (parent.get(node) == node) return node;
        int ulp = findUltParent(parent.get(node));
        parent.set(node, ulp);
        return ulp;
    }

    public void unionByRank(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv) {
            return;
        }

        if (rank.get(pu) < rank.get(pv)) {
            parent.set(pu, pv);
        } else if (rank.get(pv) < rank.get(pu)) {
            parent.set(pv, pu);
        } else {
            parent.set(pu, pv);
            rank.set(pu, rank.get(pu) + 1);
        }
    }

    public void unionBySize(int u, int v) {
        int pu = findUltParent(u);
        int pv = findUltParent(v);

        if (pu == pv) {
            return;
        }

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
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;
        Disjoint ds = new Disjoint(n);

        for (int[] swap : allowedSwaps) {
            ds.unionBySize(swap[0], swap[1]);
        }
        Map<Integer, Map<Integer, Integer>> map = new HashMap<>();

        for (int i=0; i<n; i++) {
            int parent = ds.findUltParent(i);
            map.putIfAbsent(parent, new HashMap<>());
            Map<Integer, Integer> freqMap = map.get(parent);
            freqMap.put(source[i], freqMap.getOrDefault(source[i], 0) + 1);
        }

        int dist = 0;
        for (int i=0; i<n; i++) {
            int parent = ds.findUltParent(i);
            Map<Integer, Integer> freqMap = map.get(parent);

            if (freqMap.getOrDefault(target[i], 0) > 0) {
                freqMap.put(target[i], freqMap.get(target[i]) - 1);
            } else {
                dist++;
            }
        }
        return dist;
    }
}