package DPL2;



import java.util.HashMap;
import java.util.Map;

public class CountDistinctPalindromicSubsequences {
    private static final int MOD = 1_000_000_007;

    public static int solution(String s) {
        int n = s.length();
        if (n == 0) {
            return 0;
        }

        // next[i] / prev[i]: nearest same character to the right / left
        int[] next = new int[n];
        int[] prev = new int[n];
        Map<Character, Integer> lastSeen = new HashMap<>();

        for (int i = 0; i < n; i++) {
            prev[i] = lastSeen.getOrDefault(s.charAt(i), -1);
            lastSeen.put(s.charAt(i), i);
        }

        lastSeen.clear();
        for (int i = n - 1; i >= 0; i--) {
            next[i] = lastSeen.getOrDefault(s.charAt(i), -1);
            lastSeen.put(s.charAt(i), i);
        }

        // dp[i][j]: distinct non-empty palindromic subsequences in s[i..j]
        long[][] dp = new long[n][n];

        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;

            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    // inclusion-exclusion
                    dp[i][j] = dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1];
                } else {
                    int low = next[i];
                    int high = prev[j];
                    long inner = dp[i + 1][j - 1];

                    if (low > high) {
                        // no same char inside: add "c" and "cc"
                        dp[i][j] = 2 * inner + 2;
                    } else if (low == high) {
                        // one same char inside: "c" already counted, add "cc"
                        dp[i][j] = 2 * inner + 1;
                    } else {
                        // two or more: remove duplicates
                        dp[i][j] = 2 * inner - dp[low + 1][high - 1];
                    }
                }

                // keep the value in [0, MOD)
                dp[i][j] = (dp[i][j] % MOD + MOD) % MOD;
            }
        }

        return (int) dp[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println(solution("ababda"));
    }
}