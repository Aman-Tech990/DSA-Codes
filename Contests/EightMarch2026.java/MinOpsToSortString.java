class Solution {
    public int minOperations(String s) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);
        String sorted = new String(arr);
        int n = s.length();

        boolean allSorted = true;
        for (int i=0; i<n; i++) {
            if (s.charAt(i) != sorted.charAt(i)) {
                allSorted = false;
                break;
            }
        }

        if (allSorted) return 0;
        if (n == 2) return -1;

        if (s.charAt(0) == sorted.charAt(0) || s.charAt(n-1) == sorted.charAt(n-1)) return 1;

        int a = -1, b = -1;

        for (int i=0; i<n; i++) {
            if (a == -1 && s.charAt(i) == sorted.charAt(0)) {
                a = i;
            } 
            if (s.charAt(i) == sorted.charAt(n-1)) {
                b = i;
            }
        }

        if (a == n-1 && b == 0) return 3;
        else return 2;

    }
}