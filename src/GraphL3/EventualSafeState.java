package GraphL3;

import java.util.*;

public class EventualSafeState {

    static List<Integer> eventualSafeNodes(List<List<Integer>> adj) {
        int[] state = new int[adj.size()];
        List<Integer> safe = new ArrayList<>();
        for (int i = 0; i < adj.size(); i++) {
            if (isSafe(i, adj, state)) safe.add(i);
        }
        return safe;
    }

    static boolean isSafe(int node, List<List<Integer>> adj, int[] state) {
        if (state[node] != 0) return state[node] == 2;
        state[node] = 1; // stays 1 if we find a cycle
        for (int next : adj.get(node)) {
            if (!isSafe(next, adj, state)) return false;
        }
        state[node] = 2;
        return true;
    }

    public static void main(String[] args) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 12; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0,1}, {1,2}, {2,3}, {3,4}, {3,5}, {4,6}, {5,6},
                {6,7}, {8,1}, {8,9}, {9,10}, {10,8}, {11,9}};
        for (int[] e : edges) adj.get(e[0]).add(e[1]);
        System.out.println(eventualSafeNodes(adj)); // [0, 1, 2, 3, 4, 5, 6, 7]
    }
}