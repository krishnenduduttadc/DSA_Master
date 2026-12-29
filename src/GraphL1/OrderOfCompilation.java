package GraphL1;

import java.util.*;

public class OrderOfCompilation {
    static void dfs(List<List<Integer>> adj, int node, boolean[] visited, List<Integer> order) {
        visited[node] = true;
        for (int next : adj.get(node)) {
            if (!visited[next]) dfs(adj, next, visited, order);
        }
        order.add(node); // added after everything it points to
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{5,2}, {5,0}, {4,0}, {4,1}, {2,3}, {3,1}};
        for (int[] e : edges) adj.get(e[0]).add(e[1]); // directed

        boolean[] visited = new boolean[n];
        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!visited[i]) dfs(adj, i, visited, order);
        }

        Collections.reverse(order);
        System.out.println(order); // [5, 4, 2, 3, 1, 0]
    }
}