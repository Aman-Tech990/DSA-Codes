class Trie {

    class TrieNode {
        boolean isEndOfWord;
        TrieNode[] children = new TrieNode[26];
    }

    TrieNode root;

    public Trie() {
        root = new TrieNode();
    }
    
    public void insert(String word) {
        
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
    }
    
    public boolean search(String word) {
        
        TrieNode crawler = root;
        for (int i=0; i<word.length(); i++) {
            char ch = word.charAt(i);
            int idx = ch - 'a';

            if (crawler.children[idx] == null) {
                return false;
            }

            crawler = crawler.children[idx];
        }

        return crawler.isEndOfWord;
    }
    
    public boolean startsWith(String prefix) {
        
        TrieNode crawler = root;
        for (int i=0; i<prefix.length(); i++) {
            char ch = prefix.charAt(i);
            int idx = ch - 'a';

            if (crawler.children[idx] == null) {
                return false;
            }

            crawler = crawler.children[idx];
        }

        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */