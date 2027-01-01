package RecursionAndBacktrackingL0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsDuplicate {

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        // sorting puts equal values next to each other
        Arrays.sort(nums);

        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, int start, List<Integer> subset,
                                  List<List<Integer>> result) {
        result.add(new ArrayList<>(subset));

        for (int i = start; i < nums.length; i++) {
            // skip a value already tried at this depth
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            subset.add(nums[i]);
            backtrack(nums, i + 1, subset, result);
            subset.remove(subset.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3};
        System.out.println(subsetsWithDup(nums));
    }
}