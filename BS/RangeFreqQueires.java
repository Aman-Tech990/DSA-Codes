cass RangeFreqQuery {

    HashMap<Integer, ArrayList<Integer>> map;

    public RangeFreqQuery(int[] arr) {

        map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }
    }

    private int lowerBound(ArrayList<Integer> list, int target) {

        int low = 0;
        int high = list.size() - 1;
        int ans = list.size();

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid) >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    private int upperBound(ArrayList<Integer> list, int target) {

        int low = 0;
        int high = list.size() - 1;
        int ans = list.size();

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (list.get(mid) > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public int query(int left, int right, int value) {

        if (!map.containsKey(value))
            return 0;

        ArrayList<Integer> pos = map.get(value);

        int lb = lowerBound(pos, left);
        int ub = upperBound(pos, right);

        return ub - lb;
    }
}