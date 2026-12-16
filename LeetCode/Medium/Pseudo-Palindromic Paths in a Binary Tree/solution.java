class Solution {
    public int pseudoPalindromicPaths(TreeNode root) {

        int[] freq = new int[10];

        return dfs(root, freq);
    }

    private int dfs(TreeNode node, int[] freq) {

        if (node == null) {
            return 0;
        }

        freq[node.val]++;

        int count = 0;

        if (node.left == null && node.right == null) {

            int odd = 0;

            for (int i = 1; i <= 9; i++) {
                if (freq[i] % 2 != 0) {
                    odd++;
                }
            }

            if (odd <= 1) {
                count = 1;
            }
        }

        else {
            count = dfs(node.left, freq)
                  + dfs(node.right, freq);
        }

        // Backtrack
        freq[node.val]--;

        return count;
    }
}