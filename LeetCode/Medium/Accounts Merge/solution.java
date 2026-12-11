import java.util.*;

class Solution {
    int[] parent;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    public List<List<String>> accountsMerge(
            List<List<String>> accounts) {

        int n = accounts.size();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        Map<String, Integer> emailMap = new HashMap<>();

        // Merge accounts sharing the same email
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);

                if (emailMap.containsKey(email)) {
                    union(i, emailMap.get(email));
                } else {
                    emailMap.put(email, i);
                }
            }
        }

        // Group emails by their parent account
        Map<Integer, List<String>> groups = new HashMap<>();

        for (String email : emailMap.keySet()) {
            int root = find(emailMap.get(email));

            groups.putIfAbsent(root, new ArrayList<>());
            groups.get(root).add(email);
        }

        List<List<String>> result = new ArrayList<>();

        for (int root : groups.keySet()) {
            List<String> emails = groups.get(root);

            Collections.sort(emails);
            emails.add(0, accounts.get(root).get(0));

            result.add(emails);
        }

        return result;
    }
}