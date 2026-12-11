import java.util.*;

class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));
        Set<String> visited = new HashSet<>();

        Queue<String> queue = new LinkedList<>();

        if (dead.contains("0000")) {
            return -1;
        }

        queue.offer("0000");
        visited.add("0000");

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                String current = queue.poll();

                if (current.equals(target)) {
                    return steps;
                }

                for (int j = 0; j < 4; j++) {
                    char[] arr = current.toCharArray();

                    int digit = arr[j] - '0';

                    // Rotate forward
                    arr[j] = (char) ('0' + (digit + 1) % 10);
                    String up = new String(arr);

                    // Rotate backward
                    arr[j] = (char) ('0' + (digit + 9) % 10);
                    String down = new String(arr);

                    if (!dead.contains(up) && !visited.contains(up)) {
                        queue.offer(up);
                        visited.add(up);
                    }

                    if (!dead.contains(down) && !visited.contains(down)) {
                        queue.offer(down);
                        visited.add(down);
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}