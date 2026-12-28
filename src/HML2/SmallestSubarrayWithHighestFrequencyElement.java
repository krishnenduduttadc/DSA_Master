package HML2;

import java.util.HashMap;

public class SmallestSubarrayWithHighestFrequencyElement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 2, 3, 4, 2, 5, 6, 5, 5, 7};
        solution(arr);
    }

    static void solution(int[] arr) {
        if (arr.length == 0) return;

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();
        int maxFreq = 0, start = 0, end = 0;

        for (int i = 0; i < arr.length; i++) {
            int val = arr[i];

            int f = freq.getOrDefault(val, 0) + 1;
            freq.put(val, f);

            int s = first.getOrDefault(val, i);
            first.put(val, s);

            // higher frequency, or same frequency but shorter
            if (f > maxFreq || (f == maxFreq && i - s < end - start)) {
                maxFreq = f;
                start = s;
                end = i;
            }
        }

        System.out.println("Highest frequency element: " + arr[start]);
        System.out.println("Start index: " + start);   // 8
        System.out.println("End index: " + end);       // 11
        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");            // 5 6 5 5
        }
    }
}