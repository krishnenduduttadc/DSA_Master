package DPL2;

public class MaximumSumSubarrayWithAtLeastSizeK {

    public static int maxSum(int[] arr, int k) {
        int n = arr.length;

        // maxEnd[i]: best sum of a subarray ending at index i (Kadane)
        int[] maxEnd = new int[n];
        maxEnd[0] = arr[0];
        for (int i = 1; i < n; i++) {
            maxEnd[i] = Math.max(arr[i], maxEnd[i - 1] + arr[i]);
        }

        int window = 0;
        for (int i = 0; i < k; i++) {
            window += arr[i];
        }
        int best = window;

        for (int i = k; i < n; i++) {
            window += arr[i] - arr[i - k];

            // exactly k elements
            best = Math.max(best, window);

            // more than k: extend the window to the left
            best = Math.max(best, window + maxEnd[i - k]);
        }

        return best;
    }

    public static void main(String[] args) {
        int[] arr = {5, 6, 7, 4, 3, 6, 4};
        System.out.println(maxSum(arr, 4)); // 35
    }
}