class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int rank = 1;
        Map<Integer, Integer> map = new HashMap<>();

        int[] nums = arr.clone();
        Arrays.sort(nums);

        for (int el: nums) {
            if (!map.containsKey(el)) {
                map.put(el, rank);
                rank++;
            }
        }

        int[] res = new int[n];
        for (int i=0; i<n; i++) {
            res[i] = map.get(arr[i]);
        }

        return res;
    }
}

