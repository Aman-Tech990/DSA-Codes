class Solution {
    public boolean sumGame(String num) {
        int n = num.length();

        int leftQnMarkCount = 0, rightQnMarkCount = 0;
        int leftSum = 0, rightSum = 0;

        for (int i = 0; i < n; i++) {
            char ch = num.charAt(i);

            if (ch == '?') {
                if (i < n / 2) {
                    leftQnMarkCount++;
                } else {
                    rightQnMarkCount++;
                }
            } else {
                if (i < n / 2) {
                    leftSum += ch - '0';
                } else {
                    rightSum += ch - '0';
                }
            }

        }

        int totalQnMark = leftQnMarkCount + rightQnMarkCount;
        if ((totalQnMark & 1) == 1) { // Alice wins
            return true;
        }

        int LEFT = 2 * leftSum + 9 * leftQnMarkCount;
        int RIGHT = 2 * rightSum + 9 * rightQnMarkCount;

        if (LEFT == RIGHT) { // Bob wins
            return false;
        } else { // Alice wins
            return true;
        }

    }
}