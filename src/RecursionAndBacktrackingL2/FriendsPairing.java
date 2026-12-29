package RecursionAndBacktrackingL2;

public class FriendsPairing {
    static int count = 1;

    // prints every pairing
    static void solve(int i, int n, boolean[] used, String ans) {
        if (i > n) {
            System.out.println(count++ + ". " + ans);
            return;
        }

        // already paired, skip
        if (used[i]) {
            solve(i + 1, n, used, ans);
            return;
        }

        used[i] = true;

        // option 1: stay single
        solve(i + 1, n, used, ans + "(" + i + ") ");

        // option 2: pair with a later friend
        for (int j = i + 1; j <= n; j++) {
            if (!used[j]) {
                used[j] = true;
                solve(i + 1, n, used, ans + "(" + i + "," + j + ") ");
                used[j] = false;   // backtrack
            }
        }

        used[i] = false;           // backtrack
    }

    // only counts the pairings: O(n) time, O(1) space
    static long countPairings(int n) {
        long prev = 1, curr = 1;   // answers for 0 and 1 friends

        for (int i = 2; i <= n; i++) {
            long next = curr + (i - 1) * prev;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        int n = 3;

        solve(1, n, new boolean[n + 1], "");
        System.out.println("Total: " + countPairings(n));
    }
}