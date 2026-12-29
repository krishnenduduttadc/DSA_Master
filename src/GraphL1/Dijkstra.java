package GraphL1;
import java.util.*;

public class Dijkstra {
    static void dijkstra(List<List<int[]>> adj, int src) {
        int[] dist = new int[adj.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // entries are {node, distance}, smallest distance first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0], d = cur[1];
            if (d > dist[node]) continue; // outdated entry

            for (int[] e : adj.get(node)) {
                int next = e[0], newDist = d + e[1];
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    pq.add(new int[]{next, newDist});
                }
            }
        }

        System.out.println(Arrays.toString(dist));
    }

    public static void main(String[] args) {
        int n = 7;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1,10}, {1,2,10}, {2,3,10}, {0,3,40}, {3,4,2},
                {4,5,3}, {5,6,3}, {4,6,8}, {2,5,5}};
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        dijkstra(adj, 0); // [0, 10, 20, 30, 28, 25, 28]
    }
}