class Solution {

    // private boolean check(char a, char b, char c, char d) {
    //     return (a == c && b == d) || (a == d && b == c);
    // }

    public boolean canBeEqual(String s1, String s2) {
        // // O(1) Solution
        // return check(s1.charAt(0), s1.charAt(2), s2.charAt(0), s2.charAt(2)) &&
        //        check(s1.charAt(1), s1.charAt(3), s2.charAt(1), s2.charAt(3));


        // O(26) --> 2nd Approach
        int[] even = new int[26];
        int[] odd = new int[26];

        for (int i=0; i<4; i++) {
            if (i % 2 == 0) {
                even[s1.charAt(i) - 'a']++;
                even[s2.charAt(i) - 'a']--;
            } else {
                odd[s1.charAt(i) - 'a']++;
                odd[s2.charAt(i) - 'a']--;
            }
        }

        for (int i=0; i<26; i++) {
            if (even[i] != 0 || odd[i] != 0) {
                return false;
            }
        }
        return true;
    }

}