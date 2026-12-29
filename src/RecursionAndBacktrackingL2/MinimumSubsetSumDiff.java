package RecursionAndBacktrackingL2;

import java.util.ArrayList;
import java.util.List;

public class MinimumSubsetSumDiff {
    static int minDiff;
    static boolean[] bestPick;

    static void solve(int[] arr, int idx, int count, int sum, int total, boolean[] pick) {
        if (count == arr.length / 2) {                  // first set is full
            int diff = Math.abs(total - 2 * sum);
            if (diff < minDiff) {
                minDiff = diff;
                bestPick = pick.clone();
            }
            return;
        }
        if (idx == arr.length) return;

        pick[idx] = true;                               // take
        solve(arr, idx + 1, count + 1, sum + arr[idx], total, pick);

        pick[idx] = false;                              // skip
        solve(arr, idx + 1, count, sum, total, pick);
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 2, 4};

        int total = 0;
        for (int val : arr) total += val;

        minDiff = Integer.MAX_VALUE;                    // reset before solving
        solve(arr, 0, 0, 0, total, new boolean[arr.length]);

        List<Integer> set1 = new ArrayList<>();
        List<Integer> set2 = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            (bestPick[i] ? set1 : set2).add(arr[i]);
        }

        System.out.println(minDiff);   // 0
        System.out.println(set1);      // [1, 5]
        System.out.println(set2);      // [2, 4]
    }
}