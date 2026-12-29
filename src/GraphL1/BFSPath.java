package GraphL1;
import java.util.*;

public class BFSPath {
    static void bfs(List<List<Integer>> adj, int src) {
        int[] parent = new int[adj.size()];
        Arrays.fill(parent, -1); // -1 = not visited
        parent[src] = src;       // source is its own parent

        Queue<Integer> q = new ArrayDeque<>();
        q.add(src);

        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.println(node + " " + path(parent, node));

            for (int next : adj.get(node)) {
                if (parent[next] == -1) {
                    parent[next] = node;
                    q.add(next);
                }
            }
        }
    }

    static List<Integer> path(int[] parent, int node) {
        List<Integer> result = new ArrayList<>();
        while (parent[node] != node) {
            result.add(node);
            node = parent[node];
        }
        result.add(node); // source
        Collections.reverse(result);
        return result;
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

        bfs(adj, 0);
    }
}