class Solution {
    public List<Integer> distanceK(TreeNode root,
                                   TreeNode target, int k) {

        Map<TreeNode, TreeNode> parent = new HashMap<>();

        // Step 1: Store parents
        markParents(root, null, parent);

        // Step 2: BFS from target
        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int distance = 0;

        while (!queue.isEmpty()) {

            if (distance == k) {
                break;
            }

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                // Left child
                if (node.left != null &&
                    !visited.contains(node.left)) {

                    queue.offer(node.left);
                    visited.add(node.left);
                }

                // Right child
                if (node.right != null &&
                    !visited.contains(node.right)) {

                    queue.offer(node.right);
                    visited.add(node.right);
                }

                // Parent
                TreeNode p = parent.get(node);

                if (p != null && !visited.contains(p)) {

                    queue.offer(p);
                    visited.add(p);
                }
            }

            distance++;
        }

        // Step 3: Collect all nodes at distance k
        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            result.add(queue.poll().val);
        }

        return result;
    }

    private void markParents(TreeNode node,
                             TreeNode par,
                             Map<TreeNode, TreeNode> parent) {

        if (node == null) {
            return;
        }

        parent.put(node, par);

        markParents(node.left, node, parent);
        markParents(node.right, node, parent);
    }
}