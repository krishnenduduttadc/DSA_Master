package GraphL1;

import java.util.ArrayList;

import java.util.*;

public class PerfectFriends {
    static int size(List<List<Integer>> adj, int node, boolean[] visited) {
        visited[node] = true;
        int count = 1;
        for (int next : adj.get(node)) {
            if (!visited[next]) count += size(adj, next, visited);
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 5;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] friendships = {{0,1}, {1,2}, {2,3}, {3,4}};
        for (int[] f : friendships) {
            adj.get(f[0]).add(f[1]);
            adj.get(f[1]).add(f[0]);
        }

        boolean[] visited = new boolean[n];
        long pairs = 0;
        int seen = 0; // students in earlier groups

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                int s = size(adj, i, visited);
                pairs += (long) s * seen;
                seen += s;
            }
        }

        System.out.println(pairs); // 0
    }
}