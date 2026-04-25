class Solution {

    // Trie Class Signature
    class TrieNode {
        boolean isEndOfWord;
        String word;
        TrieNode[] children = new TrieNode[26];
    }

    public void insert(String word, TrieNode root) {

        TrieNode crawler = root;

        for (int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            int idx = ch - 'a';
 
            if (crawler.children[idx] == null) {
                crawler.children[idx] = new TrieNode();
            }   

            crawler = crawler.children[idx];
        }

        crawler.isEndOfWord = true;
        crawler.word = word;
    }

    private void findTrieWords(int row, int col, int n, int m, TrieNode root, char[][] board, List<String> res) {

        if (row < 0 || row >= n || col < 0 || col >= m) {
            return;
        }

        if (board[row][col] == '$' || root.children[board[row][col] - 'a'] == null) {
            return;
        }

        char ch = board[row][col];
        
        root = root.children[ch - 'a'];
        if (root.isEndOfWord) {
            res.add(root.word);
            root.isEndOfWord = false;
        }
        
        // Marking visited
        board[row][col] = '$';

        findTrieWords(row-1, col, n, m, root, board, res);
        findTrieWords(row+1, col, n, m, root, board, res);
        findTrieWords(row, col-1, n, m, root, board, res);
        findTrieWords(row, col+1, n, m, root, board, res);

        // Backtrack
        board[row][col] = ch;
    }


    public List<String> findWords(char[][] board, String[] words) {
        int n = board.length, m = board[0].length;
        List<String> res = new ArrayList<>();
        TrieNode root = new TrieNode();

        // Insertion in trie
        for (String word: words) {
            insert(word, root);
        }

        for (int i=0; i<n; i++) {
            for (int j=0; j<m; j++) {

                char ch = board[i][j];
                if (root.children[ch - 'a'] != null) {
                    findTrieWords(i, j, n, m, root, board, res);
                }
            }
        }

        return res;
    }
}