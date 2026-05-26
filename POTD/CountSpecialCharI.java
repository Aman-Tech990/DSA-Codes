class Solution {
    public int numberOfSpecialChars(String word) {
        Set<Character> set = new HashSet<>();
        boolean[] present = new boolean[128];

        for (char ch: word.toCharArray()) {
            present[ch] = true;
            if (Character.isLowerCase(ch)) {
                set.add(ch);
            }
        }

        int count = 0;
        for (char ch: set) {
            if (present[Character.toUpperCase(ch)]) {
                count++;
            }
        }

        return count;
    }
}