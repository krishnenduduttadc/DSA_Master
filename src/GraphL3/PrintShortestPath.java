package GraphL3;

import java.util.*;

class PrintShortestPath {

    // nodes are 1..n, find the shortest path from 1 to n
    static List<Integer> shortestPath(int n, List<List<int[]>> adj) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        int[] dist = new int[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[1] = 0;
        pq.add(new int[]{1, 0});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            if (cur[1] > dist[node]) continue; // outdated entry

            for (int[] edge : adj.get(node)) {
                int next = edge[0];
                int newDist = dist[node] + edge[1];
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    parent[next] = node;
                    pq.add(new int[]{next, newDist});
                }
            }
        }

        if (dist[n] == Integer.MAX_VALUE) return List.of(-1);

        List<Integer> path = new ArrayList<>();
        for (int node = n; node != -1; node = parent[node]) path.add(node);
        Collections.reverse(path);
        return path;
    }

    static void addEdge(List<List<int[]>> adj, int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
    }

    public static void main(String[] args) {
        int n = 5;
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        addEdge(adj, 1, 2, 2);
        addEdge(adj, 2, 5, 5);
        addEdge(adj, 2, 3, 4);
        addEdge(adj, 1, 4, 1);
        addEdge(adj, 4, 3, 3);
        addEdge(adj, 3, 5, 1);

        System.out.println(shortestPath(n, adj)); // [1, 4, 3, 5]
    }
}