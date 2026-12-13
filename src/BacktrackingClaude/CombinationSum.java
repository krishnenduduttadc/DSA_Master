package BacktrackingClaude;

import java.util.*;

public class CombinationSum {
    static List<List<Integer>> result = new ArrayList<>();

    static void backtrack(int[] cand, int remaining, int start, List<Integer> path) {
        if (remaining == 0) {                     // found a valid combination
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < cand.length; i++) {
            if (cand[i] > remaining) continue;    // PRUNE: too big
            path.add(cand[i]);
            backtrack(cand, remaining - cand[i], i, path);   // i, not i+1: reuse allowed
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        backtrack(new int[]{2, 3, 6, 7}, 7, 0, new ArrayList<>());
        System.out.println(result);   // [[2, 2, 3], [7]]
    }
}