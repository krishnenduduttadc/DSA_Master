package GraphL1;

import java.util.*;

public class Hamiltonian {
    static List<List<Integer>> adj = new ArrayList<>();
    static List<Integer> path = new ArrayList<>();
    static boolean[] visited;

    static void dfs(int node) {
        visited[node] = true;       // choose
        path.add(node);

        if (path.size() == adj.size()) {
            boolean isCycle = adj.get(node).contains(path.get(0));
            System.out.println(path + (isCycle ? " cycle" : " path"));
        } else {
            for (int next : adj.get(node)) {
                if (!visited[next]) dfs(next);   // explore
            }
        }

        visited[node] = false;      // un-choose
        path.remove(path.size() - 1);
    }

    public static void main(String[] args) {
        int n = 6;
        visited = new boolean[n];
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1}, {0,3}, {1,2}, {2,3}, {3,4}, {4,5}, {2,4}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        dfs(0); // [0, 1, 2, 3, 4, 5] path
    }
}