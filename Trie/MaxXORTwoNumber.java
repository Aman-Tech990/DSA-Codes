class Solution {

    class TrieNode {
        TrieNode left;
        TrieNode right;
    }

    // Insertion in Trie
    private void insert(TrieNode root, int num) {

        TrieNode crawl = root;

        for (int i = 31; i >= 0; i--) {
            int currBit = (num >> i) & 1;
            if (currBit == 0) {
                if (crawl.left == null) {
                    crawl.left = new TrieNode();
                }
                crawl = crawl.left;
            } else {
                if (crawl.right == null) {
                    crawl.right = new TrieNode();
                }
                crawl = crawl.right;
            }
        }

    }

    private int getMax(int num, TrieNode root) {

        TrieNode crawl = root;
        int res = 0;

        for (int i = 31; i >= 0; i--) {
            int currBit = (num >> i) & 1;
            if (currBit == 0) {
                if (crawl.right != null) {
                    // res = res | (1 << i) eqv. to Math.pow(2, i)
                    res |= (1 << i) * 1;
                    crawl = crawl.right;
                } else {
                    res |= (1 << i) * 0;
                    crawl = crawl.left;
                }
            } else {
                if (crawl.left != null) {
                    res |= (1 << i) * 1;
                    crawl = crawl.left;
                } else {
                    res |= (1 << i) * 0;
                    crawl = crawl.right;
                }
            }
        }

        return res;
    }

    public int findMaximumXOR(int[] nums) {
        int n = nums.length;
        TrieNode root = new TrieNode();
        int maxRes = 0;

        for (int num : nums) {
            insert(root, num);
        }

        for (int i = 0; i < n; i++) {
            int temp = getMax(nums[i], root);
            maxRes = Math.max(maxRes, temp);
        }

        return maxRes;
    }
}

