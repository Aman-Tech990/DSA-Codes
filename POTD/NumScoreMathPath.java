class Pair {
    int maxScore;
    int maxPath;
    public Pair(int maxScore, int maxPath) {
        this.maxScore = maxScore;
        this.maxPath = maxPath;
    }
}

class Solution {

    private int n;
    private int MOD = 1_000_000_007;

    private int getIntFromChar(char ch) {
        return ch != 'S' ? ch - '0' : 0;
    }

    private boolean isValid(int i, int j, List<String> board) {
        return (i>=0 && i<n && j>=0 && j<n && board.get(i).charAt(j) != 'X');
    }

    private Pair solve(int i, int j, List<String> board, Pair[][] dp) {
        if (board.get(i).charAt(j) == 'E') {
            return new Pair(0, 1);
        }

        if (board.get(i).charAt(j) == 'X') {
            return new Pair(0, 0);
        }

        if (dp[i][j] != null) {
            return dp[i][j];
        }

        int upScore = 0, upPath = 0;
        int leftScore = 0, leftPath = 0;
        int diagScore = 0, diagPath = 0;

        char ch = board.get(i).charAt(j);

        // moving upward
        if (isValid(i-1, j, board)) {
            Pair p = solve(i-1, j, board, dp);
            upScore += p.maxScore;
            upPath += p.maxPath;

            if (upPath > 0) {
                upScore += getIntFromChar(ch);
            }
        }

        // moving leftward
        if (isValid(i, j-1, board)) {
            Pair p = solve(i, j-1, board, dp);
            leftScore += p.maxScore;
            leftPath += p.maxPath;

            if (leftPath > 0) {
                leftScore += getIntFromChar(ch);
            }
        }

        // moving diagonally
        if (isValid(i-1, j-1, board)) {
            Pair p = solve(i-1, j-1, board, dp);
            diagScore += p.maxScore;
            diagPath += p.maxPath;

            if (diagPath > 0) {
                diagScore += getIntFromChar(ch);
            }
        }

        // now assign the best path among them
        int bestScore = 0;
        int bestPath = 0;

        if ((upScore == leftScore) && (leftScore == diagScore)) {
            bestScore = upScore;
            bestPath = upPath + leftPath + diagPath;
        } else if (upScore == leftScore) {
            bestScore = upScore;
            bestPath = upPath + leftPath;

            if ((diagScore > bestScore) || ((diagScore == upScore) && diagPath > bestPath)) {
                bestScore = diagScore;
                bestPath = diagPath;
            }  
        } else if (leftScore == diagScore) {
            bestScore = leftScore;
            bestPath = leftPath + diagPath;

            if ((upScore > bestScore) || ((upScore == bestScore) && upPath > bestPath)) {
                bestScore = upScore;
                bestPath = upPath;
            }  
        } else {
            bestScore = upScore;
            bestPath = upPath;

            if ((leftScore > bestScore) || ((leftScore == bestScore) && leftPath > bestPath)) {
                bestScore = leftScore;
                bestPath = leftPath;
            }

            if ((diagScore > bestScore) || ((diagScore == bestScore) && diagPath > bestPath)) {
                bestScore = diagScore;
                bestPath = diagPath;
            } 
        }

        return dp[i][j] = new Pair(bestScore, bestPath % MOD);
    }

    public int[] pathsWithMaxScore(List<String> board) {
        n = board.size();
        Pair[][] dp = new Pair[n][n];

        Pair res = solve(n-1, n-1, board, dp);

        return new int[]{res.maxScore, res.maxPath};
    }

}