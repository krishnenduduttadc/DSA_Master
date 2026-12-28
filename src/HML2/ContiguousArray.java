package HML2;

import java.util.HashMap;

public class ContiguousArray {
    public static void main(String[] args) {
        int[] arr = {0, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 1};
        System.out.println(sol(arr));   // 12
    }

    private static int sol(int[] arr) {
        HashMap<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);   // empty prefix
        int sum = 0, best = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i] == 1 ? 1 : -1;
            firstSeen.putIfAbsent(sum, i);                // keep earliest index
            best = Math.max(best, i - firstSeen.get(sum));
        }
        return best;
    }
}