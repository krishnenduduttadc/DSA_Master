package GraphL1;

import java.util.*;

public class IterativeDFS {
    static void dfs(List<List<Integer>> adj, int src) {
        boolean[] visited = new boolean[adj.size()];
        int[] parent = new int[adj.size()];
        parent[src] = -1;

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(src);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited[node]) continue;
            visited[node] = true;
            System.out.println(node + " " + path(parent, node));

            for (int next : adj.get(node)) {
                if (!visited[next]) {
                    parent[next] = node; // latest push wins
                    stack.push(next);
                }
            }
        }
    }

    static List<Integer> path(int[] parent, int node) {
        LinkedList<Integer> result = new LinkedList<>();
        for (; node != -1; node = parent[node]) result.addFirst(node);
        return result;
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1}, {0,3}, {1,2}, {2,3}, {3,4}, {4,5}, {2,4}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        dfs(adj, 0); // visits 0 3 4 2 1 5
    }
}