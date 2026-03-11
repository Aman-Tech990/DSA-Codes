class Solution {
    public int totalFruit(int[] arr) {
        int n = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
        int left = 0, maxFruit = 0;

        for (int right = 0; right<n; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            while (map.size() > 2) {
                map.put(arr[left], map.get(arr[left]) - 1);
                if (map.get(arr[left]) == 0) map.remove(arr[left]);
                left++;
            }

            maxFruit = Math.max(maxFruit, right - left +1);
        }
        return maxFruit;
    }
}