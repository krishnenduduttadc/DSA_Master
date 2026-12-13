package BacktrackingClaude;

import java.util.*;

public class Permutations {
    static List<List<Integer>> result = new ArrayList<>();

    static void backtrack(int[] nums, boolean[] used, List<Integer> path) {
        if (path.size() == nums.length) {         // base case: complete permutation
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;                // prune: already in the path
            used[i] = true;                       // CHOOSE
            path.add(nums[i]);
            backtrack(nums, used, path);          // EXPLORE
            path.remove(path.size() - 1);         // UN-CHOOSE
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        backtrack(new int[]{1, 2, 3}, new boolean[3], new ArrayList<>());
        System.out.println(result);
    }
}
