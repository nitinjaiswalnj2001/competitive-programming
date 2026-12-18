class CombinationIterator {

    List<String> list = new ArrayList<>();
    int index = 0;

    public CombinationIterator(String characters,
                               int combinationLength) {

        solve(characters, combinationLength, 0, "");
    }

    void solve(String s, int k, int start, String curr) {

        if (curr.length() == k) {
            list.add(curr);
            return;
        }

        for (int i = start; i < s.length(); i++) {

            solve(s, k, i + 1, curr + s.charAt(i));
        }
    }

    public String next() {
        return list.get(index++);
    }

    public boolean hasNext() {
        return index < list.size();
    }
}