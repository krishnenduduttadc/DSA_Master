package DPL2;

import java.util.ArrayDeque;
import java.util.Deque;

public class PrintAllLIS {

    public static void printAllLIS(int[] arr) {
        int n = arr.length;

        // dp[i]: length of the LIS ending at index i
        int[] dp = new int[n];
        int longest = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            longest = Math.max(longest, dp[i]);
        }

        // start from every index where an LIS can end
        for (int i = 0; i < n; i++) {
            if (dp[i] == longest) {
                backtrack(arr, dp, i, new ArrayDeque<>());
            }
        }
    }

    private static void backtrack(int[] arr, int[] dp, int i, Deque<Integer> path) {
        path.addFirst(arr[i]);

        if (dp[i] == 1) {
            System.out.println(path);
        } else {
            for (int j = i - 1; j >= 0; j--) {
                if (dp[j] == dp[i] - 1 && arr[j] < arr[i]) {
                    backtrack(arr, dp, j, path);
                }
            }
        }

        path.removeFirst();
    }

    public static void main(String[] args) {
        int[] arr = {10, 22, 9, 33, 21, 50, 41, 60, 80, 3};
        printAllLIS(arr);
    }
}