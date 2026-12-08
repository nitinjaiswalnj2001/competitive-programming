class Solution {

    public int minExtraChar(String s, String[] dictionary) {

        HashSet<String> set = new HashSet<>();

        for (String word : dictionary) {
            set.add(word);
        }

        int n = s.length();

        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {

            // Option 1: Current character is extra
            dp[i] = 1 + dp[i + 1];

            // Option 2: Find a dictionary word
            for (int j = i; j < n; j++) {

                String word = s.substring(i, j + 1);

                if (set.contains(word)) {
                    dp[i] = Math.min(dp[i], dp[j + 1]);
                }
            }
        }

        return dp[0];
    }
}