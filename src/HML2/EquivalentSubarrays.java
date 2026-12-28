package HML2;

import java.util.HashMap;
import java.util.HashSet;

public class EquivalentSubarrays {
    public static long equivalentSubarrays(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int x : arr) set.add(x);
        int k = set.size();

        HashMap<Integer, Integer> map = new HashMap<>();
        int left = 0;
        long ans = 0;

        for (int right = 0; right < arr.length; right++) {
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            while (map.size() == k) {
                ans += arr.length - right;   // all ends from right onwards

                int old = arr[left++];
                map.put(old, map.getOrDefault(old, 0) - 1);
                if (map.get(old) == 0) map.remove(old);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 3, 2, 3};
        System.out.println(equivalentSubarrays(arr));   // 5
    }
}