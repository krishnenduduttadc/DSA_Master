package HML2;

import java.util.Arrays;
import java.util.HashMap;

public class DoublePairArray {
    public static boolean solution(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        Integer[] sorted = new Integer[arr.length];

        for (int i = 0; i < arr.length; i++) {
            sorted[i] = arr[i];
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
        }

        // smallest absolute value first
        Arrays.sort(sorted, (a, b) -> Integer.compare(Math.abs(a), Math.abs(b)));

        for (int x : sorted) {
            if (freq.getOrDefault(x, 0) == 0) continue;       // already paired
            freq.put(x, freq.getOrDefault(x, 0) - 1);         // use x

            if (freq.getOrDefault(2 * x, 0) == 0) return false;
            freq.put(2 * x, freq.getOrDefault(2 * x, 0) - 1); // use its double
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = {3, 1, 3, 6};
        System.out.println(solution(arr));   // false: 1 has no partner
    }
}