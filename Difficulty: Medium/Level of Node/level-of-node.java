import java.util.*;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();
        if (x >= V) return -1;
        if (x == 0) return 0;

        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        visited[0] = true;
        int level = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int curr = q.poll();

                if (curr == x) {
                    return level;
                }

                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.add(neighbor);
                    }
                }
            }
            level++;
        }

        return -1; // x is not reachable from 0
    }
}
