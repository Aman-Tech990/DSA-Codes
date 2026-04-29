class Solution {

    class TrieNode {
        boolean isEndOfWord;
        TrieNode[] children = new TrieNode[26];
    }

    private void insertTrie(TrieNode root, String word) {
        int n = word.length();
        TrieNode crawler = root;

        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            if (crawler.children[ch - 'a'] == null) {
                crawler.children[ch - 'a'] = new TrieNode();
            }
            crawler = crawler.children[ch - 'a'];
        }
        crawler.isEndOfWord = true;
    }

    private boolean searchTrie(TrieNode root, String word) {
        int n = word.length();
        TrieNode crawler = root;

        for (int i = 0; i < n; i++) {
            char ch = word.charAt(i);
            if (crawler.children[ch - 'a'] == null) {
                return false;
            }
            crawler = crawler.children[ch - 'a'];
        }
        return true;
    }

    public int prefixCount(String[] words, String pref) {

        TrieNode root = new TrieNode();

        // Build Trie
        for (String word : words) {
            insertTrie(root, word);
        }

        int count = 0;

        for (String word : words) {
            if (word.length() >= pref.length() &&
                searchTrie(root, word.substring(0, pref.length())) &&
                word.startsWith(pref)) {
                count++;
            }
        }

        return count;
    }
}