class Solution {
    public int cntSubarrays(int[] arr, int k) {
        // USING PREFFIX + HASHMAP
        // int n = arr.length;
        // int[] pref = new int[n];
        // pref[0] = arr[0];
        
        // for (int i=1; i<n; i++) {
        //     pref[i] = pref[i-1] + arr[i];
        // }
        
        // int count = 0;
        // Map<Integer, Integer> map = new HashMap<>();
        // map.put(0,1);
        
        // for (int right = 0; right < n; right++) {
        //     if (map.containsKey(pref[right] - k)) {
        //         count += map.get(pref[right] - k);
        //     }
            
        //     map.put(pref[right], map.getOrDefault(pref[right], 0) + 1);
        // }
        // return count;
        
        // USING SUM ARRAY + HASHMAP
        int n = arr.length;
        int count = 0, sum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        
        for (int i = 0; i < n; i++) {
            sum += arr[i]; 
            
            if (map.containsKey(sum - k)) {
                count += map.get(sum-k);
            }
            
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        
        return count;
        
    }
}