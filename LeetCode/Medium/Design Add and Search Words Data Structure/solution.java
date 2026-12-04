class WordDictionary {

    WordDictionary[] children =
        new WordDictionary[26];

    boolean isEnd = false;

    public WordDictionary() {
    }

    public void addWord(String word) {
        WordDictionary node = this;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (node.children[index] == null) {
                node.children[index] =
                    new WordDictionary();
            }

            node = node.children[index];
        }

        node.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, this);
    }

    private boolean dfs(String word, int i,
                        WordDictionary node) {

        if (i == word.length()) {
            return node.isEnd;
        }

        char ch = word.charAt(i);

        if (ch == '.') {

            for (WordDictionary child : node.children) {

                if (child != null &&
                    dfs(word, i + 1, child)) {
                    return true;
                }
            }

            return false;
        }

        int index = ch - 'a';

        if (node.children[index] == null) {
            return false;
        }

        return dfs(word, i + 1, node.children[index]);
    }
}