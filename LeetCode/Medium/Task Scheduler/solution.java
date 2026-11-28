
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        int maxFreq = 0;

        for (char task : tasks) {
            freq[task - 'A']++;
            maxFreq = Math.max(maxFreq, freq[task - 'A']);
        }

        int count = 0;

        for (int f : freq) {
            if (f == maxFreq) {
                count++;
            }
        }

        int time = (maxFreq - 1) * (n + 1) + count;

        return Math.max(tasks.length, time);
    }
}
