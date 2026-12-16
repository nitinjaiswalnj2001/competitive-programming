class Solution {
    public int sumNumbers(TreeNode root) {
        return dfs(root, 0);
    }

    private int dfs(TreeNode node, int current) {

        if (node == null) {
            return 0;
        }

        current = current * 10 + node.val;

        // Leaf node
        if (node.left == null && node.right == null) {
            return current;
        }

        int leftSum = dfs(node.left, current);
        int rightSum = dfs(node.right, current);

        return leftSum + rightSum;
    }
}