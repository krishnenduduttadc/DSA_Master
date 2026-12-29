package GraphL1;
import java.util.*;

public class BFS {
    static void bfs(List<List<Integer>> adj, int start) {
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[adj.size()];

        q.add(start);
        visited[start] = true;

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int next : adj.get(node)) {
                if (!visited[next]) {
                    visited[next] = true;
                    q.add(next);
                }
            }
        }
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1}, {0,2}, {2,3}, {1,3}, {1,4}, {3,4}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        bfs(adj, 0); // 0 1 2 3 4
    }
}