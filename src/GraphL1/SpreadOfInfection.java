package GraphL1;

import java.util.ArrayDeque;
import java.util.ArrayList;

import java.util.*;

public class SpreadOfInfection {
    static int infected(List<List<Integer>> adj, int src, int t) {
        if (t < 1) return 0;

        boolean[] visited = new boolean[adj.size()];
        Queue<Integer> q = new ArrayDeque<>();
        q.add(src);
        visited[src] = true;
        int count = 1; // source is infected at time 1

        for (int time = 2; time <= t && !q.isEmpty(); time++) {
            for (int i = q.size(); i > 0; i--) { // one time step
                for (int next : adj.get(q.poll())) {
                    if (!visited[next]) {
                        visited[next] = true;
                        q.add(next);
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1}, {1,2}, {2,3}, {0,3}, {3,4}, {4,5}, {5,6}, {4,6}};
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        System.out.println(infected(adj, 6, 3)); // 4
    }
}
