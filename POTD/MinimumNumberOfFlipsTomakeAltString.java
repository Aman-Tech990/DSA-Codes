class Solution {
    public int minFlips(String s) {
        int n = s.length();
        // Using S+S approach i.e., SC -> O(2*n) appraoch 
        // s = (s+s);
        StringBuilder s1 = new StringBuilder();
        StringBuilder s2 = new StringBuilder();

        // for (int i=0; i<2*n; i++) {
        //     if (i % 2 == 0) {
        //         s1.append('0');
        //         s2.append('1');
        //     } else {
        //         s1.append('1');
        //         s2.append('0');
        //     }
        // }

        int i=0, j=0, result = Integer.MAX_VALUE;
        int flip1 = 0, flip2 = 0;

        // Using Modulo Concept --> Now SC : O(n)

        // Now going for O(1) solution SC
        while (j < 2*n) {

            char expectedS1 = (j % 2 == 0) ? '0' : '1';
            char expectedS2 = (j % 2 == 0) ? '1' : '0';

            if (s.charAt(j % n) != expectedS1) {
                flip1++;
            }

            if (s.charAt(j % n) != expectedS2) {
                flip2++;
            }

            if (j-i+1 > n) {
                
                expectedS1 = (i % 2 == 0) ? '0' : '1';
                expectedS2 = (i % 2 == 0) ? '1' : '0';

                if (s.charAt(i % n) != expectedS1) {
                    flip1--;
                }

                if (s.charAt(i % n) != expectedS2) {
                    flip2--;
                }

                i++;
            }

            if (j-i+1 == n) {
                result = Math.min(result, Math.min(flip1, flip2));
            }

            j++;
        }
        return result;
    }
}