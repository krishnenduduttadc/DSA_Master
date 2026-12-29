package GraphL1;

import java.util.*;

public class MinimumWireRequiredToConnectAllPC {
    static int prim(List<List<int[]>> adj) {
        boolean[] visited = new boolean[adj.size()];
        // entries are {node, edge weight}, cheapest first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{0, 0});
        int total = 0, count = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            if (visited[node]) continue;

            visited[node] = true;
            total += cur[1];
            count++;

            for (int[] e : adj.get(node)) {
                if (!visited[e[0]]) pq.add(e);
            }
        }

        return count == adj.size() ? total : -1; // -1 = can't connect all
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1,2}, {0,2,3}, {1,2,1}, {1,3,4},
                {2,4,5}, {3,4,3}, {3,5,2}};
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        System.out.println(prim(adj)); // 12
    }
}