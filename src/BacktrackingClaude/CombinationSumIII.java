package BacktrackingClaude;

import java.util.*;

public class CombinationSumIII {
    static void bt(int start, int k, int rem, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == k) {
            if (rem == 0) res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i <= 9; i++) {
            if (i > rem) break;                       // prune
            path.add(i);
            bt(i + 1, k, rem - i, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<List<Integer>> res = new ArrayList<>();
        bt(1, 3, 9, new ArrayList<>(), res);
        System.out.println(res);   // [[1, 2, 6], [1, 3, 5], [2, 3, 4]]
    }
}
