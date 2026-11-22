class Solution {
    List<List<Integer>> adj;
    private int[] resultSize;
    private int[] last;

    private void solve(int currNode, int[] parent, String s) {
        int chIdx = s.charAt(currNode) - 'a';
        int nearestAnc = last[chIdx];
        last[chIdx] = currNode;

        for (int child : adj.get(currNode)) {
            solve(child, parent, s);
        }

        last[chIdx] = nearestAnc;

        if (currNode != 0) {
            int newParent = parent[currNode]; // old parent
            if (nearestAnc != -1) {
                newParent = nearestAnc;
            }

            parent[currNode] = newParent;
            resultSize[newParent] += resultSize[currNode];
        }
    }

    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 1; i < n; i++) {
            int u = parent[i];
            int v = i;
            adj.get(u).add(v);
        }

        resultSize = new int[n];
        last = new int[26];
        Arrays.fill(resultSize, 1);
        Arrays.fill(last, -1);

        solve(0, parent, s);

        return resultSize;
    }
}