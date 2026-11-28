
class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> freq[b - 'a'] - freq[a - 'a']
        );

        for (char c = 'a'; c <= 'z'; c++) {
            if (freq[c - 'a'] > 0) {
                pq.offer(c);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (pq.size() >= 2) {
            char a = pq.poll();
            char b = pq.poll();

            ans.append(a);
            ans.append(b);

            freq[a - 'a']--;
            freq[b - 'a']--;

            if (freq[a - 'a'] > 0) pq.offer(a);
            if (freq[b - 'a'] > 0) pq.offer(b);
        }

        if (!pq.isEmpty()) {
            char c = pq.poll();

            if (freq[c - 'a'] > 1) return "";

            ans.append(c);
        }

        return ans.toString();
    }
}
