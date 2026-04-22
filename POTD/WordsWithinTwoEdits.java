class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        
        List<String> res = new ArrayList<>();
        
        for (String q: queries) {
            for (String d: dictionary) {
                int left = 0, right = 0, k = 0;
                
                while (left < q.length()) {
                    
                    if (q.charAt(left) != d.charAt(right)) {
                        k++;
                    }

                    if (k > 2) {
                        break;
                    }
                    
                    left++; 
                    right++;
                }
                
                if (k <= 2) {
                    res.add(q);
                    break;
                }
            }
        }

        System.out.println(res);
        return res; 
    }
}