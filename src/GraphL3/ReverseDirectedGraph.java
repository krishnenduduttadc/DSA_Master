package GraphL3;

import java.util.*;

public class ReverseDirectedGraph {
    static List<List<Integer>> newGraph(int size) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < size; i++) g.add(new ArrayList<>());
        return g;
    }

    static List<List<Integer>> reverse(List<List<Integer>> adj) {
        List<List<Integer>> rev = newGraph(adj.size());
        for (int u = 0; u < adj.size(); u++) {
            for (int v : adj.get(u)) rev.get(v).add(u);
        }
        return rev;
    }

    public static void main(String[] args) {
        List<List<Integer>> adj = newGraph(6); // nodes 1..5, index 0 unused
        int[][] edges = {{1,3}, {1,2}, {3,4}, {4,5}};
        for (int[] e : edges) adj.get(e[0]).add(e[1]);

        System.out.println(reverse(adj)); // [[], [], [1], [1], [3], [4]]
    }
}
