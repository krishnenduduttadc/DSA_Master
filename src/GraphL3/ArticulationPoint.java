package GraphL3;

import java.util.*;

public class ArticulationPoint {
    private int timer = 1;
    private int[] tin, low;
    private boolean[] isCut;

    List<Integer> articulationPoints(List<List<Integer>> adj) {
        int n = adj.size();
        timer = 1;
        tin = new int[n];   // when the node was visited, 0 = not yet
        low = new int[n];   // earliest time reachable from its subtree
        isCut = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (tin[i] == 0) dfs(i, -1, adj);
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (isCut[i]) ans.add(i);
        }
        return ans.isEmpty() ? List.of(-1) : ans;
    }

    private void dfs(int node, int parent, List<List<Integer>> adj) {
        tin[node] = low[node] = timer++;
        int children = 0;

        for (int next : adj.get(node)) {
            if (next == parent) continue;

            if (tin[next] == 0) {
                dfs(next, node, adj);
                children++;
                low[node] = Math.min(low[node], low[next]);
                // non-root: child can't get above node without it
                if (parent != -1 && low[next] >= tin[node]) isCut[node] = true;
            } else {
                low[node] = Math.min(low[node], tin[next]); // back edge
            }
        }
        // root: cut point only if it has 2+ DFS children
        if (parent == -1 && children > 1) isCut[node] = true;
    }

    public static void main(String[] args) {
        int[][] edges = {{0,1}, {1,4}, {2,4}, {2,3}, {3,4}};
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) { // the fix
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        System.out.println(new ArticulationPoint().articulationPoints(adj)); // [1, 4]
    }
}