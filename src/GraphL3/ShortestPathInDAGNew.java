package GraphL3;
import java.util.*;

class ShortestPathInDAGNew {

    static int[] shortestPath(List<List<int[]>> adj) {
        int n = adj.size();
        // 1. topological sort
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) dfs(i, adj, visited, stack);
        }

        // 2. relax edges in topological order
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (dist[node] == Integer.MAX_VALUE) continue; // unreachable
            for (int[] edge : adj.get(node)) {
                dist[edge[0]] = Math.min(dist[edge[0]], dist[node] + edge[1]);
            }
        }

        // 3. mark unreachable nodes
        for (int i = 0; i < n; i++) {
            if (dist[i] == Integer.MAX_VALUE) dist[i] = -1;
        }
        return dist;
    }

    static void dfs(int node, List<List<int[]>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[node] = true;
        for (int[] edge : adj.get(node)) {
            if (!visited[edge[0]]) dfs(edge[0], adj, visited, stack);
        }
        stack.push(node); // pushed after all its descendants
    }
    //main
    public static void main(String[] args) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 6; i++) adj.add(new ArrayList<>());
        // {to, weight}
        adj.get(0).add(new int[]{1, 2});
        adj.get(0).add(new int[]{4, 1});
        adj.get(4).add(new int[]{5, 4});
        adj.get(4).add(new int[]{2, 2});
        adj.get(1).add(new int[]{2, 3});
        adj.get(2).add(new int[]{3, 6});
        adj.get(5).add(new int[]{3, 1});
        System.out.println(Arrays.toString(shortestPath(adj))); // [0, 2, 3, 6, 1, 5]
    }
}