package HML2;

import java.util.HashSet;

public class LengthofLargestSubarraywithContiguousElements {
    public static void main(String[] args) {
        int[] arr = {9, 2, 1, 5, 6, 23, 24, 22, 23, 19, 17, 16, 18, 39, 0};
        System.out.println(sol(arr));   // 4: {19, 17, 16, 18}
    }

    static int sol(int[] arr) {
        int best = 0;

        for (int i = 0; i < arr.length; i++) {
            HashSet<Integer> seen = new HashSet<>();
            int min = arr[i], max = arr[i];

            for (int j = i; j < arr.length; j++) {
                if (!seen.add(arr[j])) break;   // duplicate found

                min = Math.min(min, arr[j]);
                max = Math.max(max, arr[j]);

                if (max - min == j - i) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
}