class Solution {

    class TrieNode {
        boolean isEndOfWord;
        TrieNode[] children = new TrieNode[26];
    }

    private int searchTrie(TrieNode root, String word) {

        int n = word.length();
        TrieNode crawler = root;

        for (int i=0; i<n; i++) {
            char ch = word.charAt(i);
            if (crawler.children[ch - 'a'] == null) {
                return -1;
            }
            crawler = crawler.children[ch - 'a']; 
            if (crawler.isEndOfWord) {
                return i;
            }
        }

        return -1;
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
        }

        crawler.isEndOfWord = true;
    }

    public String replaceWords(List<String> dictionary, String sentence) {
        int n = dictionary.size();
        String[] words = sentence.split(" ");

        // Build Trie
        TrieNode root = new TrieNode();

        // Trie Insertion
        for (int i=0; i<n; i++) {
            insertTrie(root, dictionary.get(i));
        }

        // Computing for answer 
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<words.length; i++) {
            int idx = searchTrie(root, words[i]);
            if (idx != -1) {
                sb.append(words[i].substring(0, idx + 1));
            } else {
                sb.append(words[i]);
            }
            sb.append(" ");
        }

        return sb.toString().trim();
    }
}