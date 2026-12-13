class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;

        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[n * n + 1];

        queue.offer(1);
        visited[1] = true;

        int moves = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                int current = queue.poll();

                if (current == n * n) {
                    return moves;
                }

                // Try all dice values
                for (int dice = 1; dice <= 6; dice++) {
                    int next = current + dice;

                    if (next > n * n) {
                        break;
                    }

                    int[] pos = getPosition(next, n);

                    int row = pos[0];
                    int col = pos[1];

                    // Follow snake or ladder
                    if (board[row][col] != -1) {
                        next = board[row][col];
                    }

                    if (!visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }

            moves++;
        }

        return -1;
    }

    private int[] getPosition(int num, int n) {
        int rowFromBottom = (num - 1) / n;
        int col = (num - 1) % n;

        int row = n - 1 - rowFromBottom;

        // Reverse column for alternate rows
        if (rowFromBottom % 2 == 1) {
            col = n - 1 - col;
        }

        return new int[]{row, col};
    }
}