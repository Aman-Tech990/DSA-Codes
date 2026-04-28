class Solution {

    class TrieNode {
        int count;
        TrieNode[] children = new TrieNode[26];
    }

    private void insertTrie(TrieNode root, String word) {
        int n = word.length();
        TrieNode crawler = root;

        for (int i=0; i<n; i++) {
            char ch = word.charAt(i);
            if (crawler.children[ch - 'a'] == null) {
                crawler.children[ch - 'a'] = new TrieNode();
            }
            crawler = crawler.children[ch - 'a'];
            crawler.count++;
        }
    }

    private int searchTrie(TrieNode root, String word) {
        int n = word.length();
        TrieNode crawler = root;
        int score = 0;

        for (int i=0; i<n; i++) {
            char ch = word.charAt(i);
            crawler = crawler.children[ch - 'a'];
            score += crawler.count;
        }
        return score;
    }

    public int[] sumPrefixScores(String[] words) {
        int n = words.length;
        int[] res = new int[n];

        TrieNode root = new TrieNode();

        // Trie Insertion
        for (String word: words) {
            insertTrie(root, word);
        }

        // Score Computation
        for (int i=0; i<n; i++) {
            res[i] = searchTrie(root, words[i]);
        }

        return res;
    }
}