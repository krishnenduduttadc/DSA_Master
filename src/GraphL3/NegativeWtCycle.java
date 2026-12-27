package GraphL3;
import java.util.*;

public class NegativeWtCycle {

    // edges are {from, to, weight}, for a directed graph
    static boolean hasNegativeCycle(int n, List<int[]> edges) {
        long[] dist = new long[n]; // all 0, so every cycle gets checked
        for (int pass = 0; pass < n; pass++) {
            boolean changed = false;
            for (int[] e : edges) {
                if (dist[e[0]] + e[2] < dist[e[1]]) {
                    dist[e[1]] = dist[e[0]] + e[2];
                    changed = true;
                }
            }
            if (!changed) return false; // settled, no negative cycle
        }
        return true; // still improving on the nth pass
    }

    public static void main(String[] args) {
        List<int[]> edges = new ArrayList<>(List.of(
                new int[]{0, 1, 2}, new int[]{0, 2, 4},
                new int[]{1, 2, 1}, new int[]{1, 3, 7},
                new int[]{2, 3, 3}, new int[]{3, 4, 2},
                new int[]{4, 5, 5}
        ));

        System.out.println(hasNegativeCycle(6, edges)); // false

        edges.add(new int[]{4, 2, -6}); // cycle 2→3→4→2 = 3 + 2 - 6 = -1
        System.out.println(hasNegativeCycle(6, edges)); // true
    }
}