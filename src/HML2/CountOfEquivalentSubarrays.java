package HML2;

import java.util.HashMap;
import java.util.HashSet;

public class CountOfEquivalentSubarrays {
    public static void main(String[] args) {
        int[] arr = {2, 5, 3, 5, 2, 4, 1, 3, 1, 4};
        System.out.println(count(arr));
    }

    private static long count(int[] arr) {
        HashSet<Integer> distinct = new HashSet<>();
        for (int val : arr) distinct.add(val);
        int k = distinct.size();

        HashMap<Integer, Integer> window = new HashMap<>();
        int left = 0;
        long ans = 0;

        for (int val : arr) {                       // expand to the right
            window.merge(val, 1, Integer::sum);

            while (window.size() == k) {            // shrink while still valid
                if (window.merge(arr[left], -1, Integer::sum) == 0) {
                    window.remove(arr[left]);
                }
                left++;
            }
            ans += left;   // starts 0..left-1 work for this end
        }
        return ans;
    }
}