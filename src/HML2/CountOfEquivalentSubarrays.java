package HML2;

import java.util.HashMap;
import java.util.HashSet;

public class CountOfEquivalentSubarrays {
    public static void main(String[] args) {
        int[] arr = {2, 5, 3, 5, 2, 4, 1, 3, 1, 4};
        System.out.println(count(arr));   // 15
    }

    private static long count(int[] arr) {
        HashSet<Integer> distinct = new HashSet<>();
        for (int val : arr) distinct.add(val);
        int k = distinct.size();

        HashMap<Integer, Integer> window = new HashMap<>();
        int left = 0;
        long ans = 0;

        for (int val : arr) {                       // expand to the right
            window.put(val, window.getOrDefault(val, 0) + 1);

            while (window.size() == k) {            // has every value, so shrink
                int old = arr[left++];
                window.put(old, window.getOrDefault(old, 0) - 1);
                if (window.get(old) == 0) window.remove(old);
            }
            ans += left;   // starts 0..left-1 work for this end
        }
        return ans;
    }
}