
package GraphL3;
import java.util.*;

public class Dijkstra {

    static int[] dijkstra(List<List<int[]>> adj, int src) {
        int[] dist = new int[adj.size()];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // {node, distance}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            if (cur[1] > dist[node]) continue; // outdated entry

            for (int[] edge : adj.get(node)) {
                int next = edge[0];
                int newDist = dist[node] + edge[1];
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    pq.add(new int[]{next, newDist});
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 3; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,1,1}, {0,2,6}, {1,2,3}}; // undirected
        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
            adj.get(e[1]).add(new int[]{e[0], e[2]});
        }

        System.out.println(Arrays.toString(dijkstra(adj, 2))); // [4, 3, 0]
    }
}