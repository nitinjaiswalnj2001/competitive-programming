class Solution {
    public int maxLength(List<String> arr) {
        return backtrack(arr, 0, "");
    }

    int backtrack(List<String> arr, int index, String temp) {

        if (index == arr.size()) {
            return temp.length();
        }

        // Not pick
        int notPick = backtrack(arr, index + 1, temp);

        // Pick
        int pick = 0;

        String combined = temp + arr.get(index);

        if (isUnique(combined)) {
            pick = backtrack(arr, index + 1, combined);
        }

        return Math.max(pick, notPick);
    }

    boolean isUnique(String s) {
        HashSet<Character> set = new HashSet<>();

        for (char ch : s.toCharArray()) {
            if (set.contains(ch)) {
                return false;
            }

            set.add(ch);
        }

        return true;
    }
}