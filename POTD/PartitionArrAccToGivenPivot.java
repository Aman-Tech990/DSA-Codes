class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int n = nums.length;
        List<Integer> smaller = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> greater = new ArrayList<>();

        for (int el : nums) {
            if (el < pivot) {
                smaller.add(el);
            } else if (el == pivot) {
                equal.add(el);
            } else {
                greater.add(el);
            }
        }

        int[] res = new int[n];
        int idx = 0;

        for (int el : smaller) {
            res[idx++] = el;
        }

        for (int el : equal) {
            res[idx++] = el;
        }

        for (int el : greater) {
            res[idx++] = el;
        }

        return res;
    }
}