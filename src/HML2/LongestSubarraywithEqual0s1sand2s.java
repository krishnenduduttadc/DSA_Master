package HML2;

import java.util.HashMap;

public class LongestSubarraywithEqual0s1sand2s {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 0, 1, 0, 1, 2, 1, 2, 2, 0, 1};
        System.out.println(sol(arr));   // 9
    }

    private static int sol(int[] arr) {
        HashMap<String, Integer> firstSeen = new HashMap<>();
        firstSeen.put("0#0", -1);   // empty prefix
        int[] count = new int[3];
        int best = 0;

        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
            String key = (count[1] - count[0]) + "#" + (count[2] - count[1]);

            int first = firstSeen.getOrDefault(key, i);
            firstSeen.put(key, first);              // keeps earliest index
            best = Math.max(best, i - first);
        }
        return best;
    }
}