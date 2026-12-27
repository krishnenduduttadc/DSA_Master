package GraphL3;

import java.util.*;

public class NumberOfWaysToArrive {

    static int countPaths(List<List<int[]>> adj) {
        int MOD = 1_000_000_007;
        int n = adj.size();
        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        ways[0] = 1;

        // {node, distance}
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[]{0, 0});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            int node = (int) cur[0];
            if (cur[1] > dist[node]) continue; // outdated entry

            for (int[] edge : adj.get(node)) {
                int next = edge[0];
                long newDist = dist[node] + edge[1];

                if (newDist < dist[next]) {          // shorter: replace count
                    dist[next] = newDist;
                    ways[next] = ways[node];
                    pq.add(new long[]{next, newDist});
                } else if (newDist == dist[next]) {  // tie: add count
                    ways[next] = (ways[next] + ways[node]) % MOD;
                }
            }
        }
        return ways[n - 1];
    }

    static void addEdge(List<List<int[]>> adj, int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
    }

    public static void main(String[] args) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 7; i++) adj.add(new ArrayList<>());

        int[][] edges = {{0,6,7}, {0,1,2}, {1,2,3}, {1,3,3}, {6,3,3},
                {3,5,1}, {6,5,1}, {2,5,1}, {0,4,5}, {4,6,2}};
        for (int[] e : edges) addEdge(adj, e[0], e[1], e[2]);

        System.out.println(countPaths(adj)); // 4
    }
}