package BacktrackingClaude;

import java.util.*;

public class Subsets {
    static List<List<Integer>> result = new ArrayList<>();

    static void backtrack(int[] nums, int start, List<Integer> path) {

        result.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        backtrack(new int[]{1, 2, 3}, 0, new ArrayList<>());
        System.out.println(result);
    }
}
