package BacktrackingClaude;

import java.util.*;

public class PartitionKSubsets {
    static boolean bt(int[] a, int i, int[] bucket, int target) {
        if (i < 0) return true;                       // all numbers placed
        for (int j = 0; j < bucket.length; j++) {
            if (bucket[j] + a[i] > target) continue;
            bucket[j] += a[i];
            if (bt(a, i - 1, bucket, target)) return true;
            bucket[j] -= a[i];
            if (bucket[j] == 0) break;                // empty buckets are symmetric
        }
        return false;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 3, 5, 2, 1};
        int k = 4;
        int sum = Arrays.stream(nums).sum();
        boolean ok = sum % k == 0;
        if (ok) {
            Arrays.sort(nums);                        // ascending; we iterate from the end
            ok = bt(nums, nums.length - 1, new int[k], sum / k);
        }
        System.out.println(ok);   // true  ({5}, {1,4}, {2,3}, {2,3})
    }
}
