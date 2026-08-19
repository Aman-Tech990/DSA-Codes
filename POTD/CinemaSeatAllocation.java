class Solution {

    private boolean isAvl(int seat, Set<Integer> reserved) {
        return !reserved.contains(seat);
    }

    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Set<Integer>> map = new HashMap<>();

        for (int[] res: reservedSeats) {
            int row = res[0];
            int seat = res[1];
            map.computeIfAbsent(row, k -> new HashSet<>()).add(seat);
        }

        int res = (n - map.size()) * 2;

        for (Map.Entry<Integer, Set<Integer>> it: map.entrySet()) {
            int row = it.getKey();
            Set<Integer> seats = it.getValue();

            boolean groupA = isAvl(2, seats) && isAvl(3, seats) && isAvl(4, seats) && isAvl(5, seats);
            boolean groupB = isAvl(4, seats) && isAvl(5, seats) && isAvl(6, seats) && isAvl(7, seats);
            boolean groupC = isAvl(6, seats) && isAvl(7, seats) && isAvl(8, seats) && isAvl(9, seats);

            if (groupA && groupC) {
                res += 2;
            } else if (groupA || groupB || groupC) {
                res += 1;
            }
        }

        return res;
    }
}