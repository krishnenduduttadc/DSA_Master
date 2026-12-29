package GraphL1;

import java.util.*;

public class Prim {
    static void prim(List<List<int[]>> adj) {
        boolean[] visited = new boolean[adj.size()];
        // entries are {node, from, weight}, cheapest first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.add(new int[]{0, -1, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0], from = cur[1], wt = cur[2];
            if (visited[node]) continue;
            visited[node] = true;

            if (from != -1) System.out.println(node + "-" + from + "@" + wt);

            for (int[] e : adj.get(node)) { // e = {neighbor, weight}
                if (!visited[e[0]]) pq.add(new int[]{e[0], node, e[1]});
            }
        }
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1,10}, {1,2,10}, {2,3,10}, {0,3,40},
                {3,4,2}, {4,5,3}, {5,6,3}, {4,6,8}};
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        prim(adj);
    }
}
