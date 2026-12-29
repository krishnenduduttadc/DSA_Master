package GraphL1;
import java.util.*;

public class ConnectedComponents {
    static void dfs(List<List<Integer>> adj, int node, boolean[] visited, List<Integer> comp) {
        visited[node] = true;
        comp.add(node);

        for (int next : adj.get(node)) {
            if (!visited[next]) dfs(adj, next, visited, comp);
        }
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1}, {0,2}, {1,2}, {2,3}, {3,4}, {4,5}, {5,3}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[n];
        List<List<Integer>> components = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                List<Integer> comp = new ArrayList<>();
                dfs(adj, i, visited, comp);
                components.add(comp);
            }
        }

        System.out.println(components); // [[0, 1, 2, 3, 4, 5]]
    }
}