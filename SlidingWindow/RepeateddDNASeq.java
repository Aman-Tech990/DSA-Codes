class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        int n = s.length();
        int left = 0;
        int right = left + 9;
        List<String> res = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();

        while (right < n) {
            String sub = s.substring(left, right + 1);
            map.put(sub, map.getOrDefault(sub, 0) + 1);
            left++;
            right++;
        }

        for (Map.Entry<String, Integer> it : map.entrySet()) {
            String key = it.getKey();
            int count = it.getValue();
            if (count > 1) {
                res.add(key);
            }
        }
        return res;
    }
}