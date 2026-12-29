package HML2;

public class MaximumConsecutiveOnes2 {
    public static int solution(int[] arr, int k) {
        int left = 0, zeros = 0, best = 0;

        for (int right = 0; right < arr.length; right++) {
            if (arr[right] == 0) zeros++;

            while (zeros > k) {                     // too many flips needed
                if (arr[left++] == 0) zeros--;
            }

            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 0, 1, 1};
        System.out.println(solution(arr, 1));   // 3
    }
}