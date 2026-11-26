class Solution {

    private final int MOD = (int) (1e9 + 7);

    private long getPower(int base, int exp) {
        if (exp == 0) {
            return 1L;
        }

        long half = getPower(base, exp / 2);
        long halfSqr = (half * half) % MOD;

        if ((exp & 1) == 1) {
            return (1L * base * halfSqr) % MOD;
        }

        return halfSqr;
    }

    private boolean check(int[] nums, int size, int base) {
        long hash = 0;
        long p = getPower(base, size - 1);

        Map<Long, Integer> map = new HashMap<>();
        int i = 0, j = 0, n = nums.length;

        while (j < n) {
            hash = ((hash * base) + nums[j]) % MOD;

            if (j - i + 1 < size) {
                j++;
            } else {
                map.put(hash, map.getOrDefault(hash, 0) + 1);
                hash = (hash - (p * nums[i] % MOD) + MOD) % MOD;

                i++;
                j++;
            }
        }

        for (Map.Entry<Long, Integer> it : map.entrySet()) {
            if (it.getValue() == 1) {
                return true;
            }
        }

        return false;
    }

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;

        int l = 1, r = n, res = n, base = Integer.MIN_VALUE;
        for (int el : nums) {
            base = Math.max(base, el);
        }

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (check(nums, mid, base)) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return res;

        // ______ BRUTE FORCE ________
        // Map<List, Integer> map = new HashMap<>();

        // for (int i=0; i<n; i++) {
        // List<Integer> list = new ArrayList<>();
        // for (int j=i; j<n; j++) {
        // list.add(nums[j]);
        // map.put(new ArrayList<>(list), map.getOrDefault(list, 0) + 1);
        // }
        // }

        // int minLen = Integer.MAX_VALUE;
        // for (Map.Entry<List, Integer> it: map.entrySet()) {
        // if (it.getValue() == 1) {
        // minLen = Math.min(minLen, it.getKey().size());
        // }
        // }

        // return minLen;
    }
}