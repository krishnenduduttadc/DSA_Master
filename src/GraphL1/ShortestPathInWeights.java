package GraphL1;

import java.util.ArrayList;
import java.util.PriorityQueue;

import java.util.*;

public class ShortestPathInWeights {
    static void dijkstra(List<List<int[]>> adj, int src) {
        int[] dist = new int[adj.size()];
        int[] parent = new int[adj.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        parent[src] = -1;

        // entries are {node, distance}, smallest distance first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0], d = cur[1];
            if (d > dist[node]) continue; // outdated entry

            System.out.println(node + " via " + path(parent, node) + " @ " + d);

            for (int[] e : adj.get(node)) {
                int next = e[0], newDist = d + e[1];
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    parent[next] = node;
                    pq.add(new int[]{next, newDist});
                }
            }
        }
    }

    static List<Integer> path(int[] parent, int node) {
        LinkedList<Integer> result = new LinkedList<>();
        for (; node != -1; node = parent[node]) result.addFirst(node);
        return result;
    }

    public static void main(String[] args) {
        int n = 6;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1,10}, {0,3,40}, {1,2,10}, {2,3,10},
                {3,4,2}, {4,5,3}, {2,4,3}, {4,1,5}};
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        dijkstra(adj, 0);
    }
}
