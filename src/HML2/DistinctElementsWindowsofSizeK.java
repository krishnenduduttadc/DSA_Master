package HML2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DistinctElementsWindowsofSizeK {
    public static List<Integer> countDistinct(int[] arr, int k) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> freq = new HashMap<>();

        for (int end = 0; end < arr.length; end++) {
            freq.put(arr[end], freq.getOrDefault(arr[end], 0) + 1);   // acquire

            if (end >= k - 1) {                    // window is full
                result.add(freq.size());

                int old = arr[end - k + 1];        // release
                freq.put(old, freq.getOrDefault(old, 0) - 1);
                if (freq.get(old) == 0) freq.remove(old);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 5, 6, 3, 2, 3, 2, 4, 5, 2, 2, 2, 2, 3, 6};
        System.out.println(countDistinct(arr, 4));
        // [3, 3, 4, 3, 2, 3, 4, 3, 3, 2, 1, 2, 3]
    }
}