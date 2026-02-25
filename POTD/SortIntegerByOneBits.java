class Solution {
    public int[] sortByBits(int[] arr) {
        int n = arr.length;
        // -------------PQ-APPROACH----------------
        // PriorityQueue<Integer> pq = new PriorityQueue<>(
        // (a,b) -> {
        // int bitA = Integer.bitCount(a);
        // int bitB = Integer.bitCount(b);

        // if (bitA == bitB) {
        // return a-b;
        // }

        // return bitA - bitB;
        // }
        // );

        // for (int num : arr) {
        // pq.offer(num);
        // }

        // int[] res = new int[n];
        // int i = 0;

        // while(!pq.isEmpty()) {
        // res[i++] = pq.poll();
        // }

        // return res;

        // -------------------ARRAY-SORTING APPROACH-----------------
        Integer[] nums = new Integer[n];
        for (int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }

        Arrays.sort(nums, (a, b) -> {
            int bitA = Integer.bitCount(a);
            int bitB = Integer.bitCount(b);

            if (bitA == bitB) {
                return a - b;
            }

            return bitA - bitB;
        });

        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = nums[i];
        }
        return res;
    }
}