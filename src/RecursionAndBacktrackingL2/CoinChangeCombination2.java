package RecursionAndBacktrackingL2;

public class CoinChangeCombination2 {
    public static void coinChange(int start, int[] coins, int remaining, String asf) {
        if (remaining == 0) {
            System.out.println(asf + ".");
            return;
        }

        for (int i = start; i < coins.length; i++) {
            if (coins[i] > remaining) continue;

            // pass i, not i + 1, so this coin can be used again
            coinChange(i, coins, remaining - coins[i], asf + coins[i] + "-");
        }
    }

    public static void main(String[] args) {
        int[] coins = {2, 3, 5, 6, 7};
        coinChange(0, coins, 12, "");   // 10 combinations, from 2-2-2-2-2-2-. to 6-6-.
    }
}