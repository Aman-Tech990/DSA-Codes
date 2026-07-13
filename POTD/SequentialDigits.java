class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        q.offer(4);
        q.offer(5);
        q.offer(6);
        q.offer(7);
        q.offer(8);

        List<Integer> res = new ArrayList<>();
        while (!q.isEmpty()) {
            int curr = q.poll();
            
            if (curr > high) {
                break;
            }

            if (curr >= low && curr <= high) {
                res.add(curr);
            }
            int lastDig = (curr % 10);
            int newDig = lastDig+1;
            if (newDig <= 9) {
                curr = (curr * 10) + newDig;
                q.offer(curr);
            }
        }

        return res;
    }
}