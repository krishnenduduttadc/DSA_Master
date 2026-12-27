package GraphL3;

import java.util.*;

class Prim {

    static int spanningTree(List<List<int[]>> adj) {
        // entries are {node, weight}, smallest weight first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        boolean[] visited = new boolean[adj.size()];
        pq.add(new int[]{0, 0}); // start at node 0, cost 0
        int sum = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int node = cur[0];
            if (visited[node]) continue;

            visited[node] = true;
            sum += cur[1];

            for (int[] edge : adj.get(node)) {
                if (!visited[edge[0]]) pq.add(edge);
            }
        }
        return sum;
    }

    static void addEdge(List<List<int[]>> adj, int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
    }

    public static void main(String[] args) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) adj.add(new ArrayList<>());

        addEdge(adj, 0, 1, 2);
        addEdge(adj, 0, 2, 1);
        addEdge(adj, 1, 2, 1);
        addEdge(adj, 2, 3, 2);
        addEdge(adj, 3, 4, 1);
        addEdge(adj, 4, 2, 2);

        System.out.println("MST weight: " + spanningTree(adj)); // 5
    }
}