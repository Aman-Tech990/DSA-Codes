class Solution {
    // O(logN)
    private int getPosition(List<Integer> list, int q) {
        int left = 0, right = list.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) == q) {
                return mid;
            } else if (list.get(mid) < q) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        // T.C. :- O(QlogN) + O(N) S.C. :- O(N) + O(Q)
        for (int q : queries) {
            int element = nums[q];
            List<Integer> list = map.get(element);
            int size = list.size();

            if (size == 1) {
                result.add(-1);
                continue;
            }

            int pos = getPosition(list, q);
            if (pos == -1) {
                result.add(-1);
                continue;
            }
            int res = Integer.MAX_VALUE;

            // To the right distance
            int right = list.get((pos + 1) % size);
            int dist = Math.abs(q - right);
            int cirDist = n - dist;
            res = Math.min(res, Math.min(dist, cirDist));

            // To the left circular distance
            int left = list.get((pos - 1 + size) % size);
            dist = Math.abs(q - left);
            cirDist = n - dist;
            res = Math.min(res, Math.min(dist, cirDist));

            result.add(res);
        }

        return result;

    }
}

class Solution {
    // O(logN)
    private int getPosition(List<Integer> list, int q) {
        int left = 0, right = list.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) == q) {
                return mid;
            } else if (list.get(mid) < q) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        Map<Integer, List<Integer>> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        // T.C. :- O(QlogN) + O(N) S.C. :- O(N) + O(Q)
        for (int q : queries) {
            int element = nums[q];
            List<Integer> list = map.get(element);
            int size = list.size();

            if (size == 1) {
                result.add(-1);
                continue;
            }

            int pos = getPosition(list, q);
            if (pos == -1) {
                result.add(-1);
                continue;
            }
            int res = Integer.MAX_VALUE;

            // To the right distance
            int right = list.get((pos + 1) % size);
            int dist = Math.abs(q - right);
            int cirDist = n - dist;
            res = Math.min(res, Math.min(dist, cirDist));

            // To the left circular distance
            int left = list.get((pos - 1 + size) % size);
            dist = Math.abs(q - left);
            cirDist = n - dist;
            res = Math.min(res, Math.min(dist, cirDist));

            result.add(res);
        }

        return result;

    }
}