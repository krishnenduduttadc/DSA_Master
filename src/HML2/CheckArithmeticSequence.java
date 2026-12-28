package HML2;

import java.util.Arrays;

public class CheckArithmeticSequence {
    public static boolean solution(int[] arr) {
        Arrays.sort(arr);   // note: modifies the input

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] - arr[i - 1] != arr[1] - arr[0]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(solution(new int[]{3, 5, 1}));   // true
        System.out.println(solution(new int[]{1, 1, 2}));   // false
    }
}