package GraphL1;

import java.util.ArrayList;

import java.util.*;

public class PrintAllPaths {
    static List<List<Integer>> adj = new ArrayList<>();
    static List<Integer> path = new ArrayList<>();
    static boolean[] visited;

    static void dfs(int node, int dest) {
        visited[node] = true;       // choose
        path.add(node);

        if (node == dest) {
            System.out.println(path);
        } else {
            for (int next : adj.get(node)) {
                if (!visited[next]) dfs(next, dest);   // explore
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

        dfs(0, 5);
    }
}