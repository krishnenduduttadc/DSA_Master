package HML2;

import java.util.HashMap;

public class SubarraysSumsDivisiblebyK {
    public static void main(String[] args) {
        int[] arr = {2, -6, 3, 1, 2, 8, 2, 1};
        System.out.println(sol(arr, 7));   // 4
    }

    static int sol(int[] arr, int k) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);   // empty prefix
        int rem = 0, ans = 0;

        for (int val : arr) {
            rem = (rem + val % k) % k;
            if (rem < 0) rem += k;

            ans += seen.getOrDefault(rem, 0);
            seen.put(rem, seen.getOrDefault(rem, 0) + 1);
        }
        return ans;
    }
}