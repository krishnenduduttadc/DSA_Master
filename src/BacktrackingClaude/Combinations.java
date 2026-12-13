package BacktrackingClaude;

import java.util.*;

public class Combinations {
    static void bt(int start, int n, int k, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == k) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i <= n - (k - path.size()) + 1; i++) {   // prune: not enough numbers left
            path.add(i);
            bt(i + 1, n, k, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> res = new ArrayList<>();
        bt(1, 4, 2, new ArrayList<>(), res);
        System.out.println(res);
        // [[1, 2], [1, 3], [1, 4], [2, 3], [2, 4], [3, 4]]
    }
}
