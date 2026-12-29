package GraphL1;
import java.util.*;

public class BackEdge {
    static List<List<Integer>> adj = new ArrayList<>();
    static int[] state; // 0 = unvisited, 1 = on current path, 2 = done

    static void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    static void dfs(int node, int parent) {
        state[node] = 1;

        for (int next : adj.get(node)) {
            if (state[next] == 0) {
                dfs(next, node);
            } else if (state[next] == 1 && next != parent) {
                System.out.println("Back edge: " + node + " -> " + next);
            }
        }

        state[node] = 2;
    }

    public static void main(String[] args) {
        int n = 7;
        state = new int[n + 1];
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        int[][] edges = {{1,3}, {1,2}, {2,3}, {2,4}, {4,5}, {5,6}, {6,7}, {7,4}};
        for (int[] e : edges) addEdge(e[0], e[1]);

        for (int i = 1; i <= n; i++) {
            if (state[i] == 0) dfs(i, -1);
        }
    }
}