package DPL2;

public class MaxSumofTwoNonOverlappingSubarrays {

    public static int maxSum(int[] arr, int x, int y) {
        int n = arr.length;

        // prefix[i]: sum of the first i elements
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + arr[i];
        }

        // either the x-window comes first, or the y-window does
        return Math.max(best(prefix, x, y), best(prefix, y, x));
    }

    // best total when the "first" window lies before the "second" window
    private static int best(int[] prefix, int first, int second) {
        int bestFirst = Integer.MIN_VALUE;
        int result = Integer.MIN_VALUE;

        // end: where the second window ends (exclusive)
        for (int end = first + second; end < prefix.length; end++) {
            int mid = end - second;

            bestFirst = Math.max(bestFirst, prefix[mid] - prefix[mid - first]);
            result = Math.max(result, bestFirst + prefix[end] - prefix[mid]);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 1, 3, 2, 1, 8, 9, 0};
        System.out.println(maxSum(arr, 2, 3)); // 29
    }
}