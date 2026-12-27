package GraphL3;
import java.util.*;

class ShortestPathUnitWeights {

    static int[] shortestPath(List<List<Integer>> adj, int src) {
        int[] dist = new int[adj.size()];
        Arrays.fill(dist, -1); // -1 = not visited
        Queue<Integer> q = new ArrayDeque<>();
        dist[src] = 0;
        q.add(src);
        while (!q.isEmpty()) {
            int node = q.poll();
            for (int it : adj.get(node)) {
                if (dist[it] == -1) {
                    dist[it] = dist[node] + 1;
                    q.add(it);
                }
            }
        }
        return dist;
    }

    static void addEdge(List<List<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public static void main(String[] args) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 9; i++) adj.add(new ArrayList<>());
        int[][] edges = {{0,1}, {0,3}, {3,4}, {4,5}, {5,6}, {1,2}, {2,6}, {6,7}, {7,8}, {6,8}};
        for (int[] e : edges) addEdge(adj, e[0], e[1]);
        System.out.println(Arrays.toString(shortestPath(adj, 0)));
        // [0, 1, 2, 1, 2, 3, 3, 4, 4]
    }
}