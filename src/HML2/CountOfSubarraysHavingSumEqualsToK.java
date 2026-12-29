package HML2;

import java.util.HashMap;

public class CountOfSubarraysHavingSumEqualsToK {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1};
        System.out.println(solution(arr, 2));   // 2
    }

    public static int solution(int[] arr, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);   // empty prefix
        int sum = 0, ans = 0;

        for (int val : arr) {
            sum += val;
            ans += seen.getOrDefault(sum - target, 0);
            seen.put(sum, seen.getOrDefault(sum, 0) + 1);
        }
        return ans;
    }
}