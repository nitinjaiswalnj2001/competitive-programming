class Solution {
    public int minReorder(int n, int[][] connections) {

        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : connections) {
            int u = edge[0];
            int v = edge[1];

            // Original direction: needs reversal
            // if traversed from city 0
            graph.get(u).add(new int[]{v, 1});

            // Reverse direction: no reversal needed
            graph.get(v).add(new int[]{u, 0});
        }

        boolean[] visited = new boolean[n];

        return dfs(0, graph, visited);
    }

    private int dfs(int node, List<List<int[]>> graph,
                    boolean[] visited) {

        visited[node] = true;

        int count = 0;

        for (int[] edge : graph.get(node)) {
            int next = edge[0];
            int cost = edge[1];

            if (!visited[next]) {
                count += cost;
                count += dfs(next, graph, visited);
            }
        }

        return count;
    }
}