package HML2;

public class CheckIfAnArrayCanBeDividedIntoPairsWhoseSumIsDivisibleByK {
    public static void solution(int[] arr, int k) {
        int[] freq = new int[k];

        for (int val : arr) {
            freq[((val % k) + k) % k]++;   // also works for negatives
        }

        // remainder 0 pairs with itself
        if (freq[0] % 2 != 0) {
            System.out.println(false);
            return;
        }

        // remainder r pairs with k - r
        for (int r = 1; r <= k / 2; r++) {
            if (r == k - r) {              // middle remainder pairs with itself
                if (freq[r] % 2 != 0) {
                    System.out.println(false);
                    return;
                }
            } else if (freq[r] != freq[k - r]) {
                System.out.println(false);
                return;
            }
        }

        System.out.println(true);
    }

    public static void main(String[] args) {
        int[] arr = {9, 7, 5, 3};
        solution(arr, 6);   // true: (9,3) and (7,5)
    }
}