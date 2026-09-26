class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>();
        for (List<String> list: knowledge) {
            map.put(list.get(0), list.get(1));
        }

        int n = s.length();
        StringBuilder res = new StringBuilder();

        int i=0;
        while (i < n) {
            char ch = s.charAt(i);
            if (ch == '(') {
                i++;
                StringBuilder curr = new StringBuilder();
                while (s.charAt(i) != ')') {
                    curr.append(s.charAt(i));
                    i++;
                }
                if (map.containsKey(curr.toString())) {
                    res.append(map.get(curr.toString()));
                } else {
                    res.append('?');
                }
                i++;
            } else {
                res.append(ch);
                i++;
            }
        }

        return res.toString();
    }
}