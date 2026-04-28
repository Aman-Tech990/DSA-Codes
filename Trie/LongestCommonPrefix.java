class Solution {

    class TrieNode {
        char ch;
        TrieNode[] children = new TrieNode[10];
    }

    private void insertTrie(TrieNode root, int num) {
        TrieNode crawler = root;
        String numStr = String.valueOf(num);
        int n = numStr.length();

        for (int i=0; i<n; i++) {
            char ch = numStr.charAt(i);
            if (crawler.children[ch - '0'] == null) {
                crawler.children[ch - '0'] = new TrieNode();
            }
            crawler = crawler.children[ch - '0'];
        }
    }

    private int searchTrie(TrieNode root, int num) {
        TrieNode crawler = root;
        String numStr = String.valueOf(num);
        int n = numStr.length();
        int len = 0;

        for (int i=0; i<n; i++) {
            char ch = numStr.charAt(i);
            if (crawler.children[ch - '0'] == null) {
                break;
            } else {
                len++;
                crawler = crawler.children[ch - '0'];
            }
        }
        return len;
    }


    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        // ================================ HASHSET APPRAOCH =========================================
        // Set<Integer> set = new HashSet<>();
        
        // // Set Insertion
        // for (int num: arr1) {
        //     while (!set.contains(num) && (num > 0)) {
        //         set.add(num);
        //         num /= 10;
        //     }
        // }

        // // Result computiation
        // int res = 0;
        // for (int num: arr2) {
            
        //     while (!set.contains(num) && (num > 0)) {
        //         num /= 10;
        //     }
            
        //     if (num > 0) {
        //         int len = (int)Math.log10(num) + 1;
        //         res = Math.max(res, len);
        //     }
        // } 

        // return res;

        // =============================== TRIE APPRAOCH =======================================
        TrieNode root = new TrieNode();

        // Prefix Insertion
        for (int num: arr1) {
            insertTrie(root, num);
        }

        // LCP Computation
        int res = 0;
        for (int num: arr2) {
            res = Math.max(res, searchTrie(root, num));
        }

        return res;
    }
}