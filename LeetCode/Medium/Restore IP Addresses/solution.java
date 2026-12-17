class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();

        backtrack(s, 0, 0, "", ans);

        return ans;
    }

    void backtrack(String s, int index, int parts,
                   String temp, List<String> ans) {

        if (parts == 4) {
            if (index == s.length()) {
                ans.add(temp);
            }
            return;
        }

        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part = s.substring(index, index + len);

            if (part.length() > 1 && part.charAt(0) == '0') {
                break;
            }

            if (Integer.parseInt(part) > 255) {
                break;
            }

            String next;

            if (parts == 0) {
                next = part;
            } else {
                next = temp + "." + part;
            }

            backtrack(s, index + len, parts + 1, next, ans);
        }
    }
}