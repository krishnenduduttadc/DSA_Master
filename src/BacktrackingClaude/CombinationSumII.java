package BacktrackingClaude;

import java.util.*;

public class CombinationSumII {
    static void bt(int[] c, int rem, int start, List<Integer> path, List<List<Integer>> res) {
        if (rem == 0) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i < c.length; i++) {
            if (c[i] > rem) break;                               // sorted, so stop
            if (i > start && c[i] == c[i - 1]) continue;         // skip duplicate
            path.add(c[i]);
            bt(c, rem - c[i], i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] c = {10, 1, 2, 7, 6, 1, 5};
        Arrays.sort(c);
        List<List<Integer>> res = new ArrayList<>();
        bt(c, 8, 0, new ArrayList<>(), res);
        System.out.println(res);
        // [[1, 1, 6], [1, 2, 5], [1, 7], [2, 6]]
    }
}
