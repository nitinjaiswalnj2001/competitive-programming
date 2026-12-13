class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if (grid[0][0] == 1 ||
            grid[n - 1][n - 1] == 1) {
            return -1;
        }

        int[][] directions = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
        };

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{0, 0});
        grid[0][0] = 1;

        int distance = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();

                int row = cell[0];
                int col = cell[1];

                if (row == n - 1 && col == n - 1) {
                    return distance;
                }

                for (int[] dir : directions) {
                    int nr = row + dir[0];
                    int nc = col + dir[1];

                    if (nr >= 0 && nr < n &&
                        nc >= 0 && nc < n &&
                        grid[nr][nc] == 0) {

                        queue.offer(new int[]{nr, nc});

                        // Mark as visited
                        grid[nr][nc] = 1;
                    }
                }
            }

            distance++;
        }

        return -1;
    }
}