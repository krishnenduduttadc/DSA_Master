package DPL2;

public class AllPathsMinimumJumps2 {

    public static void main(String[] args) {
        int[] arr = {3, 3, 0, 2, 1, 2, 4, 2, 0, 0};
        solve(arr);
    }

    static void solve(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];   // dp[i] = min jumps from i to the end

        for (int i = n - 2; i >= 0; i--) {
            dp[i] = n;           // n means "unreachable"
            for (int j = 1; j <= arr[i] && i + j < n; j++) {
                dp[i] = Math.min(dp[i], dp[i + j] + 1);
            }
        }

        if (dp[0] == n) {
            System.out.println(-1);
            return;
        }

        System.out.println(dp[0]);
        printPaths(arr, dp, 0, "0");
    }

    static void printPaths(int[] arr, int[] dp, int i, String path) {
        if (i == arr.length - 1) {
            System.out.println(path + ".");
            return;
        }
        for (int j = 1; j <= arr[i] && i + j < arr.length; j++) {
            if (dp[i + j] == dp[i] - 1) {   // stays on a shortest path
                printPaths(arr, dp, i + j, path + "->" + (i + j));
            }
        }
    }
}
